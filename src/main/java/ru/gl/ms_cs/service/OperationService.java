package ru.gl.ms_cs.service;

import ru.gl.ms_cs.dto.operation.OperationDto;
import ru.gl.ms_cs.dto.operation.OperationTypeDto;

import java.util.List;

public interface OperationService {

    List<OperationDto> getAll();

    OperationDto get(Long id);

    List<OperationTypeDto> getOperationTypes();
}
