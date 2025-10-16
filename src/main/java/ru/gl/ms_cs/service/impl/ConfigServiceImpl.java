package ru.gl.ms_cs.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.gl.ms_cs.entity.Config;
import ru.gl.ms_cs.repository.ConfigRep;
import ru.gl.ms_cs.service.ConfigService;

@Service
public class ConfigServiceImpl implements ConfigService {

    private final ConfigRep configRep;

    @Autowired
    public ConfigServiceImpl(ConfigRep configRep) {
        this.configRep = configRep;
    }

    @Override
    public Integer getIntValue(String key) {
        return configRep.findByKey(key)
                .map(Config::getValue)
                .map(Integer::parseInt)
                .orElseThrow(() -> new IllegalArgumentException("Параметр не найден в БД"));
    }

    @Override
    public String getStringValue(String key) {
        return configRep.findByKey(key)
                .map(Config::getValue)
                .orElseThrow(() -> new IllegalArgumentException("Параметр не найден в БД"));
    }

    @Override
    public Boolean getBooleanValue(String key) {
        return configRep.findByKey(key)
                .map(Config::getValue)
                .map(Boolean::parseBoolean)
                .orElseThrow(() -> new IllegalArgumentException("Параметр не найден в БД"));
    }
}
