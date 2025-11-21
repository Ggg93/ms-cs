package ru.gl.ms_cs.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import ru.gl.ms_cs.entity.Action;

import java.util.List;

public interface ActionRep extends JpaRepository<Action, Long> {

    @Query(value = """
                SELECT *
                FROM actions a
                WHERE a.is_active = true
                  AND (
                      a.last_run_at IS NULL
                      OR a.last_run_at + (a.freq_minutes || ' minutes')::interval <= NOW()
                  )
            """, nativeQuery = true)
    List<Action> findActionsReadyForRun();
}
