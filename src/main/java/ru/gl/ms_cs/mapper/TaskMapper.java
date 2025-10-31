package ru.gl.ms_cs.mapper;

import org.springframework.stereotype.Component;
import ru.gl.ms_cs.dto.task.TaskDto;
import ru.gl.ms_cs.dto.task.TaskStatusDto;
import ru.gl.ms_cs.dto.task.TaskTypeDto;
import ru.gl.ms_cs.entity.Server;
import ru.gl.ms_cs.entity.Task;
import ru.gl.ms_cs.entity.User;
import ru.gl.ms_cs.enums.TaskStatus;
import ru.gl.ms_cs.enums.TaskType;
import ru.gl.ms_cs.exception.RecordNotFoundException;
import ru.gl.ms_cs.repository.ServerRep;
import ru.gl.ms_cs.repository.UserRep;

@Component
public class TaskMapper {

    private final ServerRep serverRep;
    private final UserRep userRep;

    public TaskMapper(ServerRep serverRep, UserRep userRep) {
        this.serverRep = serverRep;
        this.userRep = userRep;
    }

    public TaskDto toDto(Task task) {
        return new TaskDto(
                task.getId(),
                new TaskTypeDto(task.getType().name(), task.getType().getDescription()),
                new TaskStatusDto(task.getStatus().name(), task.getStatus().getDescription()),
                task.getServer().getId(),
                task.getServer().getName(),
                task.getUser().getId(),
                task.getUser().getLogin(),
                task.getAdditionalInfo(),
                task.getPeriodFrom() != null ? task.getPeriodFrom().toLocalDate() : null,
                task.getPeriodTo() != null ? task.getPeriodTo().toLocalDate() : null,
                task.getCreated(),
                task.getDone()
        );
    }

    public Task toEntity(TaskDto taskDto) {
        TaskType type = TaskType.valueOf(taskDto.getType().getName());
        TaskStatus status = taskDto.getStatus() != null
                ? TaskStatus.valueOf(taskDto.getStatus().getName())
                : TaskStatus.CREATED;
        Server server = serverRep
                .findById(taskDto.getServerId())
                .orElseThrow(() -> new RecordNotFoundException("Сервер не найден"));
        User user = userRep
                .findById(taskDto.getUserId())
                .orElseThrow(() -> new RecordNotFoundException("Пользователь не найден"));

        Task task = new Task();
        task.setDone(taskDto.getDone());
        task.setId(taskDto.getId());
        task.setCreated(taskDto.getCreated());
        task.setServer(server);
        task.setType(type);
        task.setUser(user);
        task.setAdditionalInfo(taskDto.getAdditionalInfo());
        task.setPeriodFrom(taskDto.getPeriodFrom() != null ? taskDto.getPeriodFrom().atStartOfDay() : null);
        task.setPeriodTo(taskDto.getPeriodTo() != null ? taskDto.getPeriodTo().atStartOfDay() : null);
        task.setStatus(status);
        return task;
    }
}
