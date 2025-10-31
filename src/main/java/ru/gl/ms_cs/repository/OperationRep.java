package ru.gl.ms_cs.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.gl.ms_cs.entity.Operation;

public interface OperationRep extends JpaRepository<Operation, Long> {
}
