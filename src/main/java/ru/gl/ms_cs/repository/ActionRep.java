package ru.gl.ms_cs.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.gl.ms_cs.entity.Action;

public interface ActionRep extends JpaRepository<Action, Long> {
}
