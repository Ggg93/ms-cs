package ru.gl.ms_cs.service;

import org.springframework.data.domain.Page;
import ru.gl.ms_cs.dto.operation.OperationDto;
import ru.gl.ms_cs.dto.operation.OperationTypeDto;
import ru.gl.ms_cs.entity.Operation;
import ru.gl.ms_cs.enums.OperationFilterType;
import ru.gl.ms_cs.enums.OperationSortType;
import ru.gl.ms_cs.enums.OperationType;

import java.util.List;

public interface OperationService {

    List<OperationDto> getAll();

    OperationDto get(Long id);

    List<OperationTypeDto> getOperationTypes();

    Operation createOperation(OperationType operationType, Long fk, String info);

    List<OperationSortType> getSortTypes();

    List<OperationFilterType> getFilterTypes();

    Page<OperationDto> getOperationsPaged(int page, int size, OperationSortType sortType, OperationFilterType filterType);
}
