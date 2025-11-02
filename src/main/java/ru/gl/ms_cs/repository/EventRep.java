package ru.gl.ms_cs.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.gl.ms_cs.entity.Event;

public interface EventRep extends JpaRepository<Event, Long> {
    
}
