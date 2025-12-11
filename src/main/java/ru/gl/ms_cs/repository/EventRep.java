package ru.gl.ms_cs.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import ru.gl.ms_cs.entity.Event;

import java.time.LocalDateTime;
import java.util.List;

public interface EventRep extends JpaRepository<Event, Long> {

    @Query("""
    SELECT e
    FROM Event e
    LEFT JOIN FETCH e.server
    LEFT JOIN FETCH e.app
    WHERE e.created BETWEEN :dateFrom AND :dateTo
""")
    List<Event> findAllByCreatedBetweenWithServerAndApp(LocalDateTime dateFrom, LocalDateTime dateTo);
}
