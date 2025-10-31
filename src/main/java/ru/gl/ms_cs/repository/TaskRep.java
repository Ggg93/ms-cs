package ru.gl.ms_cs.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.gl.ms_cs.entity.Task;

public interface TaskRep extends JpaRepository<Task, Long> {
}
