package ru.gl.ms_cs.scheduler;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import ru.gl.ms_cs.dto.event.EventDto;
import ru.gl.ms_cs.dto.event.EventTypeDto;
import ru.gl.ms_cs.dto.task.TaskDto;
import ru.gl.ms_cs.entity.Server;
import ru.gl.ms_cs.entity.Task;
import ru.gl.ms_cs.enums.EventType;
import ru.gl.ms_cs.enums.OperationType;
import ru.gl.ms_cs.enums.TaskStatus;
import ru.gl.ms_cs.mapper.TaskMapper;
import ru.gl.ms_cs.repository.TaskRep;
import ru.gl.ms_cs.service.EventService;
import ru.gl.ms_cs.service.OperationService;
import ru.gl.ms_cs.service.TaskService;
import ru.gl.ms_cs.service.remote.AgentApiService;

import java.time.Duration;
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
    private final TaskMapper taskMapper;

    public TasksScheduler(
            TaskRep taskRep,
            TaskService taskService,
            AgentApiService agentApiService,
            OperationService operationService,
            EventService eventService,
            TaskMapper taskMapper) {
        this.taskRep = taskRep;
        this.taskService = taskService;
        this.agentApiService = agentApiService;
        this.operationService = operationService;
        this.eventService = eventService;
        this.taskMapper = taskMapper;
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
            TaskDto taskDto = taskMapper.toDto(task);
            String operationInfo = "";
            String error = "";

            try {
                switch (task.getType()) {
                    case GET_APP_LOGS -> {
                        String response = agentApiService.sendTask(task.getServer(), taskDto);
                        log.info("Ответ агента по задаче N{}: {}", task.getId(), response);

                        operationInfo = "Задача N" + task.getId() + " успешно передана агенту и переведена в статус: " + TaskStatus.IN_WORK;
                        taskService.updateStatus(task, TaskStatus.IN_WORK); // обновим статус выполнения задачи
                    }
                }
            } catch (Exception e) {
                error = "Не удалось отправить задачу N" +
                        task.getId()
                        + ", агент="
                        + task.getServer().getId()
                        + ". Ошибка: "
                        + e.getMessage();
                log.error(error);
                log.debug("Stacktrace: ", e);

                boolean wasLastAttempt = Duration.between(task.getCreated(), LocalDateTime.now()).toMinutes() > 30L;
                if (wasLastAttempt) {
                    log.info("Не удалось отправить задачу N{} агенту N{} за полчаса. Задача переходит в ошибочный статус",
                            task.getId(),
                            task.getServer().getId());
                    taskService.updateStatus(task, TaskStatus.ERROR);
                }

                createEvent(task, wasLastAttempt ? EventType.TASK_FAILED : EventType.AGENT_DISCONNECTED);
            }

            operationInfo = error.isEmpty() ? operationInfo : error;
            operationService.createOperation(OperationType.TASK, task.getId(), operationInfo);
        }

        // находим и отменяем "зависшие" задачи
        List<Task> freezedTasks = taskRep.findAllByStatusAndCreatedBefore(TaskStatus.IN_WORK, LocalDateTime.now().minusHours(24));
        if (!freezedTasks.isEmpty()) {
            for (Task task : freezedTasks) {
                taskService.updateStatus(task, TaskStatus.ERROR);
                operationService.createOperation(
                        OperationType.TASK,
                        task.getId(),
                        "Задача N" + task.getId() + " отменена в связи с превышением контрольного времени");
                createEvent(task, EventType.TASK_FAILED);
            }
            log.info("Отменено зависших задач: {}", freezedTasks.size());
        }

        log.info("Процесс выполнения задач успешно завершен");
    }

    private void createEvent(Task task, EventType eventType) {
        Server agent = task.getServer();

        EventDto eventDto = new EventDto();
        eventDto.setServerId(agent.getId());
        eventDto.setCreated(LocalDateTime.now());

        String note = "Неизвестная ошибка при выполнении задачи";
        switch (eventType) {
            case AGENT_DISCONNECTED -> note = "Отсутствует связь с агентом \"" + agent.getName() + "\"";
            case TASK_FAILED -> note = "Не удалось отправить задачу N" + task.getId() + " за контрольное время";
        }

        eventDto.setNote(note);
        eventDto.setSent(false);

        EventTypeDto eventTypeDto = new EventTypeDto(eventType.name(), eventType.getDescription());
        eventDto.setType(eventTypeDto);

        eventDto.setServerName(agent.getName());
        eventService.createEvent(eventDto);
    }
}
