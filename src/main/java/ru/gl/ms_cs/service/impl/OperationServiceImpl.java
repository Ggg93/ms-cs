package ru.gl.ms_cs.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.gl.ms_cs.dto.operation.OperationDto;
import ru.gl.ms_cs.dto.operation.OperationTypeDto;
import ru.gl.ms_cs.entity.Operation;
import ru.gl.ms_cs.enums.OperationType;
import ru.gl.ms_cs.exception.RecordNotFoundException;
import ru.gl.ms_cs.mapper.OperationMapper;
import ru.gl.ms_cs.repository.OperationRep;
import ru.gl.ms_cs.service.OperationService;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

@Service
public class OperationServiceImpl implements OperationService {

    private final OperationRep operationRep;
    private final OperationMapper operationMapper;

    public OperationServiceImpl(OperationRep operationRep, OperationMapper operationMapper) {
        this.operationRep = operationRep;
        this.operationMapper = operationMapper;
    }

    @Transactional(readOnly = true)
    @Override
    public List<OperationDto> getAll() {
        return operationRep.findAll().stream()
                .sorted(Comparator.comparing(Operation::getId))
                .map(operationMapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    @Override
    public OperationDto get(Long id) {
        Operation operation = operationRep
                .findById(id)
                .orElseThrow(() -> new RecordNotFoundException("Операция не найдена"));
        return operationMapper.toDto(operation);
    }

    @Transactional(readOnly = true)
    @Override
    public List<OperationTypeDto> getOperationTypes() {
        return Arrays.stream(OperationType.values())
                .map(type -> new OperationTypeDto(type.name(), type.getDescription()))
                .toList();
    }

}
