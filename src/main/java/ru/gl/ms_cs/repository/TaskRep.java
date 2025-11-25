package ru.gl.ms_cs.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.gl.ms_cs.entity.Task;
import ru.gl.ms_cs.enums.TaskStatus;

import java.time.LocalDateTime;
import java.util.List;

public interface TaskRep extends JpaRepository<Task, Long> {

    List<Task> findAllByStatus(TaskStatus taskStatus);

    List<Task> findAllByStatusAndCreatedBefore(TaskStatus taskStatus, LocalDateTime dateTime);
}
