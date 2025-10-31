package ru.gl.ms_cs.service;

import org.springframework.stereotype.Service;
import ru.gl.ms_cs.dto.task.TaskDto;
import ru.gl.ms_cs.dto.task.TaskTypeDto;

import java.util.List;

@Service
public interface TaskService {

    TaskDto get(Long id);

    List<TaskDto> getAll();

    Long create(TaskDto taskDto);

    void delete(Long id);

    List<TaskTypeDto> getTaskTypes();
}
