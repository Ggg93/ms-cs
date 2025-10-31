package ru.gl.ms_cs.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.gl.ms_cs.dto.task.TaskDto;
import ru.gl.ms_cs.dto.task.TaskTypeDto;
import ru.gl.ms_cs.entity.Task;
import ru.gl.ms_cs.enums.TaskStatus;
import ru.gl.ms_cs.enums.TaskType;
import ru.gl.ms_cs.exception.BadRequestException;
import ru.gl.ms_cs.exception.ForbiddenException;
import ru.gl.ms_cs.exception.RecordNotFoundException;
import ru.gl.ms_cs.mapper.TaskMapper;
import ru.gl.ms_cs.repository.TaskRep;
import ru.gl.ms_cs.service.ServerLogService;
import ru.gl.ms_cs.service.TaskService;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRep taskRep;
    private final TaskMapper taskMapper;
    private final ServerLogService serverLogService;

    public TaskServiceImpl(TaskRep taskRep, TaskMapper taskMapper, ServerLogService serverLogService) {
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

    private void validateTaskDto(TaskDto task) {
        if (task == null) throw new BadRequestException("Задача отсутствует");
        if (task.getType() == null ) throw new BadRequestException("У задачи нет статуса");
        if (task.getServerId() == null) throw new BadRequestException("Задаче не присвоен сервер");
        if (task.getUserId() == null) throw new BadRequestException("Задаче не присвоен пользователь");
    }
}
