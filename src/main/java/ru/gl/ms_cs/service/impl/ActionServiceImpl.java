package ru.gl.ms_cs.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.gl.ms_cs.dto.action.ActionDto;
import ru.gl.ms_cs.dto.action.ActionTypeDto;
import ru.gl.ms_cs.entity.Action;
import ru.gl.ms_cs.enums.ActionType;
import ru.gl.ms_cs.exception.BadRequestException;
import ru.gl.ms_cs.exception.RecordNotFoundException;
import ru.gl.ms_cs.mapper.ActionMapper;
import ru.gl.ms_cs.repository.ActionRep;
import ru.gl.ms_cs.repository.ServerRep;
import ru.gl.ms_cs.service.ActionService;
import ru.gl.ms_cs.service.SecurityService;
import ru.gl.ms_cs.service.ServerLogService;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

@Service
public class ActionServiceImpl implements ActionService {

    private final ActionRep actionRep;
    private final ServerRep serverRep;
    private final ActionMapper actionMapper;
    private final SecurityService securityService;
    private final ServerLogService logService;

    @Autowired
    public ActionServiceImpl(ActionRep actionRep, ServerRep serverRep, ActionMapper actionMapper, SecurityService securityService, ServerLogService logService) {
        this.actionRep = actionRep;
        this.serverRep = serverRep;
        this.actionMapper = actionMapper;
        this.securityService = securityService;
        this.logService = logService;
    }

    @Transactional(readOnly = true)
    @Override
    public List<ActionDto> getAll() {
//        securityService.ensureAdmin();

        return actionRep.findAll()
                .stream()
                .sorted(Comparator.comparing(Action::getId))
                .map(actionMapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    @Override
    public ActionDto get(Long id) {
//        securityService.ensureAdmin();

        Action action = actionRep.findById(id).orElseThrow(() -> new RecordNotFoundException("Действие не найдено"));
        return actionMapper.toDto(action);
    }

    @Transactional
    @Override
    public Long create(ActionDto actionDto) {
        securityService.ensureAdmin();
        validate(actionDto);

        Action action = actionMapper.toEntity(actionDto);
        action.setCreated(LocalDateTime.now());
        actionRep.save(action);

        logService.logCreation(action);
        return action.getId();
    }

    @Transactional
    @Override
    public void update(ActionDto actionDto) {
        securityService.ensureAdmin();
        validate(actionDto);

        Action actionBeforeChanges = actionRep.findById(actionDto.getId()).orElseThrow(() -> new RecordNotFoundException("Действие не найдено"));
        Action action = actionMapper.toEntity(actionDto);
        action.setCreated(actionBeforeChanges.getCreated());
        action.setLastRun(actionBeforeChanges.getLastRun());
        actionRep.save(action);

        logService.logUpdate(actionBeforeChanges, action);
    }

    @Transactional
    @Override
    public void delete(Long actionId) {
        securityService.ensureAdmin();

        Action action = actionRep.findById(actionId).orElseThrow(() -> new RecordNotFoundException("Действие не найдено"));
        actionRep.delete(action);

        logService.logDeletion(action);
    }

    @Transactional(readOnly = true)
    @Override
    public List<ActionTypeDto> getActionTypes() {
        return Arrays.stream(ActionType.values())
                .map(a -> new ActionTypeDto(a.name(), a.getDescription()))
                .toList();
    }

    @Override
    public void updateLastRunTime(Action action) {
        Action actionBeforeChanges = actionRep.findById(action.getId()).orElseThrow(() -> new RecordNotFoundException("Действие не найдено"));
        action.setLastRun(LocalDateTime.now());

        actionRep.save(action);
        logService.logUpdate(actionBeforeChanges, action);
    }

    private void validate(ActionDto action) {
        if (action == null || action.getType() == null) throw new BadRequestException("Отсутствует действие или его тип");
        serverRep.findById(action.getServerId()).orElseThrow(() -> new RecordNotFoundException("Сервер не найден"));
        if (action.getFrequency() == null || action.getFrequency().compareTo(0) <= 0) {
            throw new BadRequestException("Частота не может быть отрицательной или равной нулю");
        }
    }


}
