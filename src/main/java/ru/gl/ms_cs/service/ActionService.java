package ru.gl.ms_cs.service;

import ru.gl.ms_cs.dto.action.ActionDto;
import ru.gl.ms_cs.dto.action.ActionTypeDto;

import java.util.List;
import java.util.Map;

public interface ActionService {

    List<ActionDto> getAll();

    ActionDto get(Long id);

    Long create(ActionDto action);

    void update(ActionDto action);

    void delete(Long actionId);

    List<ActionTypeDto> getActionTypes();
}
