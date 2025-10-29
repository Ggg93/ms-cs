package ru.gl.ms_cs.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.gl.ms_cs.entity.ServerLog;

public interface ServerLogRep extends JpaRepository<ServerLog, Long> {
}
