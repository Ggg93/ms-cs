package ru.gl.ms_cs.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.gl.ms_cs.entity.EventConfig;
import ru.gl.ms_cs.enums.EventType;

public interface EventConfigRep extends JpaRepository<EventConfig, Long> {

    boolean existsByType(EventType type);
}
