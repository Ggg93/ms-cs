package ru.gl.ms_cs.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.gl.ms_cs.dto.config.ConfigDto;
import ru.gl.ms_cs.entity.Config;
import ru.gl.ms_cs.exception.BadRequestException;
import ru.gl.ms_cs.exception.RecordNotFoundException;
import ru.gl.ms_cs.mapper.ConfigMapper;
import ru.gl.ms_cs.repository.ConfigRep;
import ru.gl.ms_cs.service.ConfigService;
import ru.gl.ms_cs.service.SecurityService;

import java.util.Comparator;
import java.util.List;

@Service
public class ConfigServiceImpl implements ConfigService {

    private final ConfigRep configRep;
    private final SecurityService securityService;
//    private final ServerLogServiceImpl serverLogService;
    private final ConfigMapper configMapper;

    @Autowired
    public ConfigServiceImpl(
            ConfigRep configRep,
            SecurityService securityService,
//            ServerLogServiceImpl serverLogService,
            ConfigMapper configMapper) {
        this.configRep = configRep;
        this.securityService = securityService;
//        this.serverLogService = serverLogService;
        this.configMapper = configMapper;
    }

    @Transactional(readOnly = true)
    @Override
    public Integer getIntValue(String key) {
        return configRep.findByKey(key)
                .map(Config::getValue)
                .map(Integer::parseInt)
                .orElseThrow(() -> new IllegalArgumentException("Параметр не найден в БД"));
    }

    @Transactional(readOnly = true)
    @Override
    public String getStringValue(String key) {
        return configRep.findByKey(key)
                .map(Config::getValue)
                .orElseThrow(() -> new IllegalArgumentException("Параметр не найден в БД"));
    }

    @Transactional(readOnly = true)
    @Override
    public Boolean getBooleanValue(String key) {
        return configRep.findByKey(key)
                .map(Config::getValue)
                .map(Boolean::parseBoolean)
                .orElseThrow(() -> new IllegalArgumentException("Параметр не найден в БД"));
    }

    @Transactional(readOnly = true)
    @Override
    public ConfigDto getConfig(Long id) {
//        securityService.ensureAdmin();

        Config config = configRep
                .findById(id)
                .orElseThrow(() -> new RecordNotFoundException("Параметр не найден"));

        return configMapper.toDto(config);
    }

    @Transactional(readOnly = true)
    @Override
    public List<ConfigDto> getConfigs() {
//        securityService.ensureAdmin();

        return configRep.findAll()
                .stream()
                .sorted(Comparator.comparing(Config::getId))
                .map(configMapper::toDto)
                .toList();
    }

    @Transactional
    @Override
    public void update(ConfigDto configDto) {
        securityService.ensureAdmin();

        validate(configDto);

        Config config = configRep
                .findByKey(configDto.getKey())
                .orElseThrow(() -> new RecordNotFoundException("Параметр не найден"));
//        Config configBeforeChanges = new Config(config);
        config.setValue(configDto.getValue());

        configRep.save(config);
//        serverLogService.logUpdate(configBeforeChanges, config);
    }

    private void validate(ConfigDto configDto) {
        if (configDto == null) throw new BadRequestException("Отсутствуют данные о параметре");
        if (configDto.getKey() == null) throw new BadRequestException("Отсутствует ключ параметра");
        if (configDto.getValue() == null) throw new BadRequestException("Отсутствует значение параметра");
    }
}
