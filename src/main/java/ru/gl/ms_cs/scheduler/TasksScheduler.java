package ru.gl.ms_cs.scheduler;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import ru.gl.ms_cs.dto.event.EventDto;
import ru.gl.ms_cs.dto.event.EventTypeDto;
import ru.gl.ms_cs.entity.Server;
import ru.gl.ms_cs.entity.Task;
import ru.gl.ms_cs.enums.EventType;
import ru.gl.ms_cs.enums.OperationType;
import ru.gl.ms_cs.enums.TaskStatus;
import ru.gl.ms_cs.repository.TaskRep;
import ru.gl.ms_cs.service.EventService;
import ru.gl.ms_cs.service.OperationService;
import ru.gl.ms_cs.service.TaskService;
import ru.gl.ms_cs.service.remote.AgentApiService;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class TasksScheduler {

    private static final Logger log = LoggerFactory.getLogger(TasksScheduler.class);
    private final TaskRep taskRep;
    private final TaskService taskService;
    private final AgentApiService agentApiService;
    private final OperationService operationService;
    private final EventService eventService;

    public TasksScheduler(
            TaskRep taskRep,
            TaskService taskService,
            AgentApiService agentApiService,
            OperationService operationService,
            EventService eventService) {
        this.taskRep = taskRep;
        this.taskService = taskService;
        this.agentApiService = agentApiService;
        this.operationService = operationService;
        this.eventService = eventService;
    }

    @Scheduled(
            initialDelayString = "60000", // 1 минута, чтобы дождаться загрузки агента, если он на том же хосте
            fixedRateString = "#{T(java.lang.Long).parseLong(@environment.getProperty('task.scheduler.fixed.delay.seconds')) * 1000}"
    )
    @Transactional
    public void process() {
        log.info("Запущен процесс выполнения задач");
        List<Task> readyForRunTasks = taskRep.findAllByStatus(TaskStatus.CREATED);
        log.info("Задач к выполнению: {}", readyForRunTasks.size());

        for (Task task : readyForRunTasks) {
            String operationInfo = "";
            String error = "";

            try {
                switch (task.getType()) {
                    case GET_APP_LOGS -> {

                    }
                }
            } catch (Exception e) {
                error = "Не удалось выполнить задачу N" +
                        task.getId()
                        + ", агент="
                        + task.getServer().getId()
                        + ". Ошибка: "
                        + e.getMessage();
                log.error(error);
                log.debug("Stacktrace: ", e);
                createEvent(task, true);
            }

            operationInfo = error.isEmpty() ? operationInfo : error;
            operationService.createOperation(OperationType.TASK, task.getId(), operationInfo);
            taskService.updateStatus(task, TaskStatus.IN_WORK); // обновим момент выполнения задачи

        }
        log.info("Процесс выполнения задач успешно завершен");
    }

    private void createEvent(Task task, boolean b) {
        Server agent = task.getServer();

        EventDto eventDto = new EventDto();
        eventDto.setServerId(agent.getId());
        eventDto.setCreated(LocalDateTime.now());

        String note = "Отсутствует связь с агентом \"" + agent.getName() + "\"";
        eventDto.setNote(note);
        eventDto.setSent(false);

        EventType eventType = EventType.AGENT_DISCONNECTED;
        EventTypeDto eventTypeDto = new EventTypeDto(eventType.name(), eventType.getDescription());
        eventDto.setType(eventTypeDto);

        eventDto.setServerName(agent.getName());
        eventService.createEvent(eventDto);
    }
}
