package ru.gl.ms_cs.service.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.gl.ms_cs.dto.task.TaskDto;
import ru.gl.ms_cs.dto.task.TaskTypeDto;
import ru.gl.ms_cs.entity.Session;
import ru.gl.ms_cs.entity.Task;
import ru.gl.ms_cs.enums.SessionSortType;
import ru.gl.ms_cs.enums.TaskSortType;
import ru.gl.ms_cs.enums.TaskStatus;
import ru.gl.ms_cs.enums.TaskType;
import ru.gl.ms_cs.exception.BadRequestException;
import ru.gl.ms_cs.exception.ForbiddenException;
import ru.gl.ms_cs.exception.RecordNotFoundException;
import ru.gl.ms_cs.mapper.TaskMapper;
import ru.gl.ms_cs.repository.TaskRep;
import ru.gl.ms_cs.service.SecurityService;
import ru.gl.ms_cs.service.ServerLogService;
import ru.gl.ms_cs.service.TaskService;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

@Service
public class TaskServiceImpl implements TaskService {

    private static final Logger log = LoggerFactory.getLogger(TaskServiceImpl.class);
    private final SecurityService securityService;
    private final TaskRep taskRep;
    private final TaskMapper taskMapper;
    private final ServerLogService serverLogService;

    public TaskServiceImpl(SecurityService securityService,
                           TaskRep taskRep,
                           TaskMapper taskMapper,
                           ServerLogService serverLogService) {
        this.securityService = securityService;
        this.taskRep = taskRep;
        this.taskMapper = taskMapper;
        this.serverLogService = serverLogService;
    }

    @Transactional(readOnly = true)
    @Override
    public TaskDto get(Long id) {
        Task task = taskRep.findById(id).orElseThrow(() -> new RecordNotFoundException("Задача не найдена"));
        return taskMapper.toDto(task);
    }

    @Transactional(readOnly = true)
    @Override
    public List<TaskDto> getAll() {
        return taskRep.findAll().stream()
                .sorted(Comparator.comparing(Task::getId))
                .map(taskMapper::toDto)
                .toList();
    }

    @Transactional
    @Override
    public Long create(TaskDto taskDto) {
        securityService.ensureAdmin();
        validateTaskDto(taskDto);

        Task task = taskMapper.toEntity(taskDto);
        task.setStatus(TaskStatus.CREATED);
        task.setCreated(LocalDateTime.now());

        taskRep.save(task);
        serverLogService.logCreation(task);
        return task.getId();
    }

    @Transactional
    @Override
    public void delete(Long id) {
        securityService.ensureAdmin();

        Task task = taskRep.findById(id).orElseThrow(() -> new RecordNotFoundException("Задача не найдена"));
        if (task.getStatus() != TaskStatus.CREATED) {
            throw new ForbiddenException("Задача может быть удалена только до начала выполнения");
        }

        taskRep.delete(task);
        serverLogService.logDeletion(task);
    }

    @Transactional(readOnly = true)
    @Override
    public List<TaskTypeDto> getTaskTypes() {
        return Arrays.stream(TaskType.values())
                .map(type -> new TaskTypeDto(type.name(), type.getDescription()))
                .toList();
    }

    @Override
    public void updateStatus(Task task, TaskStatus taskStatus) {
        Task taskBeforeChanges = taskRep.findById(task.getId())
                .orElseThrow(() -> new RecordNotFoundException("Задача не найдена"));

        task.setStatus(taskStatus);
        if (taskStatus == TaskStatus.DONE || taskStatus == TaskStatus.ERROR) {
            task.setDone(LocalDateTime.now());
        }

        taskRep.save(task);
        serverLogService.logUpdate(taskBeforeChanges, task);
        log.info("Присвоен новый статус задачи N{}: {}", task.getId(), taskStatus.name());
    }

    @Transactional(readOnly = true)
    @Override
    public List<TaskSortType> getSortTypes() {
        return Arrays.stream(TaskSortType.values()).toList();
    }

    @Transactional(readOnly = true)
    @Override
    public Page<TaskDto> getTasksPaged(int page, int size, TaskSortType sortType) {
//        securityService.ensureSupport();

        Sort sort = switch (sortType) {
            case ID_ASC -> Sort.by("id").ascending();
            case ID_DESC -> Sort.by("id").descending();
        };

        PageRequest pageRequest = PageRequest.of(page, size, sort);
        Page<Task> responsePage = taskRep.findAll(pageRequest);
        return responsePage.map(taskMapper::toDto);
    }

    private void validateTaskDto(TaskDto task) {
        if (task == null) throw new BadRequestException("Задача отсутствует");
        if (task.getType() == null) throw new BadRequestException("У задачи нет статуса");
        if (task.getServerId() == null) throw new BadRequestException("Задаче не присвоен сервер");
        if (task.getUserId() == null) throw new BadRequestException("Задаче не присвоен пользователь");

        switch (TaskType.valueOf(task.getType().getName())) {
            case GET_APP_LOGS -> {
                if (task.getApp() == null) throw new BadRequestException("Задаче не присвоено приложение");
                if (task.getPeriodFrom() == null || task.getPeriodTo() == null) throw new BadRequestException("Отсутствует период выгрузки");
            }
        }
    }
}
