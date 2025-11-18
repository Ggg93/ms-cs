package ru.gl.ms_cs.service;

import ru.gl.ms_cs.dto.operation.OperationDto;
import ru.gl.ms_cs.dto.operation.OperationTypeDto;
import ru.gl.ms_cs.entity.Operation;
import ru.gl.ms_cs.enums.OperationType;

import java.util.List;

public interface OperationService {

    List<OperationDto> getAll();

    OperationDto get(Long id);

    List<OperationTypeDto> getOperationTypes();

    Operation createOperation(OperationType operationType, Long fk);
}
