package ru.gl.ms_cs.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.gl.ms_cs.entity.Event;

import java.time.LocalDateTime;
import java.util.List;

public interface EventRep extends JpaRepository<Event, Long> {

    List<Event> findAllByCreatedBetween(LocalDateTime dateFrom, LocalDateTime dateTo);
}
