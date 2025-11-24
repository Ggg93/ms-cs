package ru.gl.ms_cs.service;

import org.springframework.stereotype.Service;
import ru.gl.ms_cs.dto.task.TaskDto;
import ru.gl.ms_cs.dto.task.TaskTypeDto;
import ru.gl.ms_cs.entity.Task;
import ru.gl.ms_cs.enums.TaskStatus;

import java.util.List;

@Service
public interface TaskService {

    TaskDto get(Long id);

    List<TaskDto> getAll();

    Long create(TaskDto taskDto);

    void delete(Long id);

    List<TaskTypeDto> getTaskTypes();

    void updateStatus(Task task, TaskStatus taskStatus);
}
