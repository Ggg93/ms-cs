package ru.gl.ms_cs.scheduler;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import ru.gl.ms_cs.config.Version;
import ru.gl.ms_cs.dto.agent.HeartbeatResponse;
import ru.gl.ms_cs.dto.event.EventDto;
import ru.gl.ms_cs.dto.event.EventTypeDto;
import ru.gl.ms_cs.entity.Action;
import ru.gl.ms_cs.enums.EventType;
import ru.gl.ms_cs.enums.OperationType;
import ru.gl.ms_cs.repository.ActionRep;
import ru.gl.ms_cs.service.ActionService;
import ru.gl.ms_cs.service.EventService;
import ru.gl.ms_cs.service.OperationService;
import ru.gl.ms_cs.service.remote.AgentApiService;
import ru.gl.ms_cs.util.StringUtils;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class ActionScheduler {

    private static final Logger log = LoggerFactory.getLogger(ActionScheduler.class);
    private final ActionRep rep;
    private final AgentApiService agentApiService;
    private final OperationService operationService;
    private final EventService eventService;
    private final ActionService actionService;

    public ActionScheduler(
            ActionRep rep,
            AgentApiService agentApiService,
            OperationService operationService,
            EventService eventService,
            ActionService actionService) {
        this.rep = rep;
        this.agentApiService = agentApiService;
        this.operationService = operationService;
        this.eventService = eventService;
        this.actionService = actionService;
    }

    @Scheduled(
            initialDelayString = "60000", // 1 минута, чтобы дождаться загрузки агента, если он на том же хосте
            fixedRateString = "#{T(java.lang.Long).parseLong(@environment.getProperty('action.scheduler.fixed.delay.seconds')) * 1000}"
    )
    @Transactional
    public void process() {
        log.info("Запущен процесс выполнения регулярных действий");
        List<Action> readyForRunActions = rep.findActionsReadyForRun();
        log.info("Действий к выполнению: {}", readyForRunActions.size());

        for (Action action : readyForRunActions) {
            String operationInfo = "";
            String error = "";

            try {
                switch (action.getType()) {
                    case AGENT_CONNECTION_CHECK -> {
                        String response = agentApiService.checkConnection(action.getServer());
                        if (StringUtils.isNullOrEmpty(response)) {
                            error = "СОБЫТИЕ: некорректный ответ проверки связи. Агент=" + action.getServer().getId();
                            log.error(error);
                            createEvent(action, false);
                        } else {
                            operationInfo = "Агент N" + action.getServer().getId() + " на связи. ОК";
                        }
                    }
                    case AGENT_HEARTBEAT_CHECK -> {
                        HeartbeatResponse response = agentApiService.checkHeartbeat(action.getServer());
                        if (!isHeartbeatOk(response)) {
                            error = "СОБЫТИЕ: агент простаивает. Агент=" + action.getServer().getId();
                            log.error(error);
                            createEvent(action, false);
                        } else {
                            StringBuilder sb = new StringBuilder();
                            sb.append("Агент работает корретно. ")
                                    .append("За последние ").append(response.getWindowMinutes()).append(" мин: ")
                                    .append("выполнено ").append(response.getChecks()).append(" проверок, ")
                                    .append("зарегистрировано ").append(response.getEvents()).append(" событий, ")
                                    .append("выполнено ").append(response.getTasks()).append(" задач. ")
                                    .append("Конфигурация получена ").append(response.getLastConfigReceivedFormatted()).append(". ")
                                    .append("OK.");
                            operationInfo = sb.toString();
                        }
                    }
                    case AGENT_VERSION_CHECK -> {
                        String response = agentApiService.checkVersion(action.getServer());
                        if (response == null || !response.equals(Version.AGENT_VERSION)) {
                            error = "СОБЫТИЕ: не совпадает версия агента. Агент=" + action.getServer().getId();
                            log.error(error);
                            createEvent(action, false);
                        } else {
                            operationInfo = "Версия агента: " + response + ". OK";
                        }
                    }
                }

            } catch (Exception e) {
                error = "Не удалось выполнить действие N" +
                        action.getId()
                        + ", агент="
                        + action.getServer().getId()
                        + ". Ошибка: "
                        + e.getMessage();
                log.error(error);
                log.debug("Stacktrace: ", e);
                createEvent(action, true);
            }

            operationInfo = error.isEmpty() ? operationInfo : error;
            operationService.createOperation(OperationType.ACTION, action.getId(), operationInfo);
            actionService.updateLastRunTime(action); // обновим момент выполнения задачи
        }
        log.info("Процесс выполнения регулярных действий успешно завершен");
    }

    private boolean isHeartbeatOk(HeartbeatResponse response) {
        if (response == null) return false;
        return response.getChecks() != 0L || response.getEvents() != 0L;
    }

    private void createEvent(Action action, boolean connectionTrouble) {
        EventDto eventDto = new EventDto();
        eventDto.setServerId(action.getServer().getId());
        eventDto.setCreated(LocalDateTime.now());

        String note = "";
        if (connectionTrouble) {
            note = "Отсутствует связь с агентом \"" + action.getServer().getName() + "\"";
        } else {
            switch (action.getType()) {
                case AGENT_CONNECTION_CHECK -> note = "Нештатный ответ агента \"" + action.getServer().getName() + "\"";
                case AGENT_HEARTBEAT_CHECK -> note = "Агент \"" + action.getServer().getName() + "\" простаивает";
                case AGENT_VERSION_CHECK -> note = "Версия агента \"" + action.getServer().getName() + "\" устарела.";
            }
        }

        eventDto.setNote(note);
        eventDto.setSent(false);

        EventType eventType = null;
        if (connectionTrouble) {
            eventType = EventType.AGENT_DISCONNECTED;
        } else {
            switch (action.getType()) {
                case AGENT_CONNECTION_CHECK -> eventType = EventType.AGENT_DISCONNECTED;
                case AGENT_HEARTBEAT_CHECK -> eventType = EventType.AGENT_BAD_HEALTH;
                case AGENT_VERSION_CHECK -> eventType = EventType.AGENT_OLD_VERSION;
            }
        }

        EventTypeDto eventTypeDto = new EventTypeDto(eventType.name(), eventType.getDescription());
        eventDto.setType(eventTypeDto);

        eventDto.setServerName(action.getServer().getName());
        eventService.createEvent(eventDto);
    }
}
