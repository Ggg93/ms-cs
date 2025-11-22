package ru.gl.ms_cs.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import ru.gl.ms_cs.entity.Operation;
import ru.gl.ms_cs.enums.OperationType;

public interface OperationRep extends JpaRepository<Operation, Long> {

    Page<Operation> findByType(Pageable pageable, OperationType type);
}
