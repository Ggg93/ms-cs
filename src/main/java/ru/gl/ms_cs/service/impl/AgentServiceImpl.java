package ru.gl.ms_cs.service.impl;

import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.gl.ms_cs.dto.agent.AgentGetConfigurationResponseDto;
import ru.gl.ms_cs.dto.agent.AgentStatusResponseDto;
import ru.gl.ms_cs.dto.app.AppDto;
import ru.gl.ms_cs.dto.auth.LoginResponseDto;
import ru.gl.ms_cs.dto.event.EventConfigDto;
import ru.gl.ms_cs.dto.event.EventDto;
import ru.gl.ms_cs.dto.event.EventTypeDto;
import ru.gl.ms_cs.dto.task.TaskDto;
import ru.gl.ms_cs.entity.*;
import ru.gl.ms_cs.enums.ConfigType;
import ru.gl.ms_cs.enums.EventType;
import ru.gl.ms_cs.enums.OperationType;
import ru.gl.ms_cs.enums.TaskStatus;
import ru.gl.ms_cs.exception.BadRequestException;
import ru.gl.ms_cs.exception.RecordNotFoundException;
import ru.gl.ms_cs.mapper.AppMapper;
import ru.gl.ms_cs.mapper.EventConfigMapper;
import ru.gl.ms_cs.repository.*;
import ru.gl.ms_cs.service.*;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class AgentServiceImpl implements AgentService {

    private static final Logger log = LoggerFactory.getLogger(AgentServiceImpl.class);
//    private static final Path LOGS_DIR = Paths.get("tasks", "logs");
    private final SessionRep sessionRep;
    private final ConfigService configService;
    private final ServerService serverService;
    private final EventConfigRep eventConfigRep;
    private final EventConfigMapper eventConfigMapper;
    private final EventService eventService;
    private final ServerLogServiceImpl serverLogService;
    private final AppRep appRep;
    private final AppMapper appMapper;
    private final TaskRep taskRep;
    private final OperationService operationService;

    public AgentServiceImpl(
            SessionRep sessionRep,
            ConfigService configService,
            ServerService serverService,
            EventConfigRep eventConfigRep,
            EventConfigMapper eventConfigMapper,
            EventService eventService,
            ServerLogServiceImpl serverLogService,
            AppRep appRep,
            AppMapper appMapper,
            TaskRep taskRep,
            OperationService operationService) {
        this.sessionRep = sessionRep;
        this.configService = configService;
        this.serverService = serverService;
        this.eventConfigRep = eventConfigRep;
        this.eventConfigMapper = eventConfigMapper;
        this.eventService = eventService;
        this.serverLogService = serverLogService;
        this.appRep = appRep;
        this.appMapper = appMapper;
        this.taskRep = taskRep;
        this.operationService = operationService;
    }

    @Override
    public boolean checkConnection() {
        return true;
    }

    @Transactional
    @Override
    public LoginResponseDto auth(HttpServletRequest request) {

        Server server = serverService.getServerByRequest(request);
        Session session = new Session();
        session.setUuid(UUID.randomUUID().toString());
        session.setServer(server);

        LocalDateTime currentTime = LocalDateTime.now();
        Integer sessionDurationInMinutes = configService.getIntValue(ConfigType.SESSION_LIFE_MINUTES.getKey());

        session.setOpenedAt(currentTime);
        session.setExpiredAt(currentTime.plusMinutes(sessionDurationInMinutes));

        sessionRep.save(session);
        serverLogService.logCreation(session);
        log.info("Сервер {} открыл сессию {}", server.getName(), session.getUuid());

        return new LoginResponseDto(session.getUuid(), null, server.getId());
    }

    @Transactional(readOnly = true)
    @Override
    public AgentGetConfigurationResponseDto getConfiguration(Long serverId) {

        AgentStatusResponseDto statusResponse = new AgentStatusResponseDto("OK", "");
        AgentGetConfigurationResponseDto response = new AgentGetConfigurationResponseDto(statusResponse);

        // собираем приложения
        List<AppDto> apps = appRep.findAllByServerId(serverId)
                .stream()
                .map(appMapper::toDto)
                .toList();
        response.getApps().addAll(apps);

        // собираем приложения
        List<EventConfigDto> eventConfigs = eventConfigRep.findAll()
                .stream()
                .map(eventConfigMapper::toDto)
                .toList();
        response.getEventConfigs().addAll(eventConfigs);

        log.info("Отправляем данные: apps={}, eventConfigs={}", apps.size(), eventConfigs.size());

        return response;
    }

    @Transactional
    @Override
    public AgentStatusResponseDto receiveEventFromAgent(EventDto eventDto) {
        eventService.createEvent(eventDto);
        return new AgentStatusResponseDto("OK", "");
    }

    @Override
    public AgentStatusResponseDto updateTaskStatus(TaskDto taskDto) {
        Task task = taskRep.findById(taskDto.getId())
                .orElseThrow(() -> new RecordNotFoundException("Задача не найдена"));
        Task taskBeforeChanges = new Task(task);

        TaskStatus status = TaskStatus.valueOf(taskDto.getStatus().getName());
        if (status != TaskStatus.DONE && status != TaskStatus.ERROR) {
            throw new ru.gl.ms_cs.exception.BadRequestException("Некорректный статус задачи");
        }

        if (status == task.getStatus()) {
            return new AgentStatusResponseDto("OK", "");
        }

        task.setStatus(status);
        task.setDone(LocalDateTime.now());
        taskRep.save(task);

        if (status == TaskStatus.ERROR) {
            createEvent(task);
        }
        serverLogService.logUpdate(taskBeforeChanges, task);
        operationService.createOperation(OperationType.TASK, task.getId(), "Задача N" + task.getId() + " завершена в статусе: " + status.name());
        log.info("Задача N{} переведена агентом в статус {}", task.getId(), status.name());

        return new AgentStatusResponseDto("OK", "");
    }

    @Override
    public void saveTaskLogs(Long taskId, InputStream inputStream) throws IOException {
        if (inputStream == null) {
            throw new BadRequestException("Логи отсутствуют");
        }

        String dir = configService.getStringValue(ConfigType.TASKS_STORAGE_DIRECTORY.getKey());
        Path outputDir = Paths.get(dir).resolve(String.valueOf(taskId)).toAbsolutePath().normalize();
        if (!Files.exists(outputDir)) Files.createDirectories(outputDir);

        String archiveName = "logs.tar.gz";
        Path target = outputDir.resolve(archiveName);

        log.info("Сохраняем логи задачи N{} в {}", taskId, target.toAbsolutePath());

        try (InputStream is = inputStream) {
            Files.copy(is, target, StandardCopyOption.REPLACE_EXISTING);
        }
    }

    private void createEvent(Task task) {
        Server agent = task.getServer();

        EventDto eventDto = new EventDto();
        eventDto.setServerId(agent.getId());
        eventDto.setCreated(LocalDateTime.now());
        eventDto.setNote("Агент не смог выполнить задачу N" + task.getId());
        eventDto.setSent(false);

        EventType eventType = EventType.TASK_FAILED;
        EventTypeDto eventTypeDto = new EventTypeDto(eventType.name(), eventType.getDescription());
        eventDto.setType(eventTypeDto);

        eventDto.setServerName(agent.getName());
        eventService.createEvent(eventDto);
    }
}
