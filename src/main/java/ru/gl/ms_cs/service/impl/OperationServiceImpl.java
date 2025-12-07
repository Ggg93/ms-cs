package ru.gl.ms_cs.service.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.gl.ms_cs.dto.operation.OperationDto;
import ru.gl.ms_cs.dto.operation.OperationTypeDto;
import ru.gl.ms_cs.entity.Operation;
import ru.gl.ms_cs.entity.Server;
import ru.gl.ms_cs.entity.Task;
import ru.gl.ms_cs.entity.User;
import ru.gl.ms_cs.entity.common.ServerRelated;
import ru.gl.ms_cs.enums.OperationFilterType;
import ru.gl.ms_cs.enums.OperationSortType;
import ru.gl.ms_cs.enums.OperationType;
import ru.gl.ms_cs.exception.RecordNotFoundException;
import ru.gl.ms_cs.mapper.OperationMapper;
import ru.gl.ms_cs.repository.OperationRep;
import ru.gl.ms_cs.service.OperationService;
import ru.gl.ms_cs.service.SecurityService;
import ru.gl.ms_cs.service.ServerLogService;
import ru.gl.ms_cs.service.common.EntityValidationService;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
public class OperationServiceImpl implements OperationService {

    private static final Logger log = LoggerFactory.getLogger(OperationServiceImpl.class);
    private final OperationRep operationRep;
    private final OperationMapper operationMapper;
    private final EntityValidationService validationService;
    private final ServerLogService serverLogService;
    private final SecurityService securityService;

    public OperationServiceImpl(
            OperationRep operationRep,
            OperationMapper operationMapper,
            EntityValidationService validationService,
            ServerLogService serverLogService,
            SecurityService securityService) {
        this.operationRep = operationRep;
        this.operationMapper = operationMapper;
        this.validationService = validationService;
        this.serverLogService = serverLogService;
        this.securityService = securityService;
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

    @Transactional
    @Override
    public Operation createOperation(OperationType operationType, Long fk, String info) {
        if (operationType == null || fk == null) throw new RuntimeException("Неверный запрос создания операции");

        Optional<ServerRelated> entityOpt = validationService.findByTypeAndId(operationType, fk);
        if (entityOpt.isEmpty()) {
            throw new RecordNotFoundException("Запись не найдена");
        }
        ServerRelated entity = entityOpt.get();
        Server server = entity.getServer();
        User user = operationType == OperationType.TASK && (entity instanceof Task)
                ? ((Task) entity).getUser()
                : null;

        Operation op = new Operation();
        op.setType(operationType);
        op.setFk(fk);
        op.setServer(server);
        op.setUser(user);
        op.setDone(LocalDateTime.now());
        op.setInfo(info);
        operationRep.save(op);

        serverLogService.logCreation(op);
        log.info("Операция N{} успешно создана", op.getId());

        return op;
    }

    @Transactional(readOnly = true)
    @Override
    public List<OperationSortType> getSortTypes() {
        return Arrays.stream(OperationSortType.values()).toList();
    }

    @Transactional(readOnly = true)
    @Override
    public List<OperationFilterType> getFilterTypes() {
        return Arrays.stream(OperationFilterType.values()).toList();
    }

    @Transactional(readOnly = true)
    @Override
    public Page<OperationDto> getOperationsPaged(
            int page,
            int size,
            OperationSortType sortType,
            OperationFilterType filterType) {
//        securityService.ensureAdmin();

        Sort sort = switch (sortType) {
            case ID_ASC -> Sort.by("id").ascending();
            case ID_DESC -> Sort.by("id").descending();
        };

        Pageable pageable = PageRequest.of(page, size, sort);

        if (filterType == OperationFilterType.ALL) {
            return operationRep.findAll(pageable).map(operationMapper::toDto);
        } else {
            return operationRep.findByType(pageable, filterType.getOperationType()).map(operationMapper::toDto);
        }
    }

}
