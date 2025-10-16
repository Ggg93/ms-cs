package ru.gl.ms_cs.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.gl.ms_cs.entity.Session;

import java.util.Optional;

public interface SessionRep extends JpaRepository<Session, Long> {
    Optional<Session> findByUuid(String uuid);
}
