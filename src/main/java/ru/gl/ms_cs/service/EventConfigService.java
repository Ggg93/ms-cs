package ru.gl.ms_cs.service;

import ru.gl.ms_cs.dto.event.EventConfigDto;

import java.util.List;

public interface EventConfigService {

    List<EventConfigDto> getAll();

    void setEmailActive(Long id, boolean active);

    void setAppActive(Long id, boolean active);

    void setBotActive(Long id, boolean active);

    void updateAll(List<EventConfigDto> eventConfigs);
}
