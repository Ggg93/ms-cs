package ru.gl.ms_cs.service;

import ru.gl.ms_cs.dto.config.ConfigDto;

import java.util.List;

public interface ConfigService {

    Integer getIntValue(String key);

    String getStringValue(String key);

    Boolean getBooleanValue(String key);

    ConfigDto getConfig(Long id);

    List<ConfigDto> getConfigs();

    void update(ConfigDto config);
}
