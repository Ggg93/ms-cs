package ru.gl.ms_cs.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.gl.ms_cs.dto.event.EventConfigDto;
import ru.gl.ms_cs.entity.EventConfig;
import ru.gl.ms_cs.exception.RecordNotFoundException;
import ru.gl.ms_cs.mapper.EventConfigMapper;
import ru.gl.ms_cs.repository.EventConfigRep;
import ru.gl.ms_cs.service.EventConfigService;
import ru.gl.ms_cs.service.SecurityService;
import ru.gl.ms_cs.service.ServerLogService;

import java.util.Comparator;
import java.util.List;

@Service
public class EventConfigServiceImpl implements EventConfigService {

    private final EventConfigRep eventConfigRep;
    private final EventConfigMapper mapper;
    private final SecurityService securityService;
    private final ServerLogService serverLogService;

    @Autowired
    public EventConfigServiceImpl(EventConfigRep eventConfigRep, EventConfigMapper mapper, SecurityService securityService, ServerLogService serverLogService) {
        this.eventConfigRep = eventConfigRep;
        this.mapper = mapper;
        this.securityService = securityService;
        this.serverLogService = serverLogService;
    }

    @Transactional(readOnly = true)
    @Override
    public List<EventConfigDto> getAll() {
//        securityService.ensureAdmin();

        return eventConfigRep.findAll()
                .stream()
                .sorted(Comparator.comparing(EventConfig::getId))
                .map(mapper::toDto)
                .toList();
    }

    @Transactional
    @Override
    public void setEmailActive(Long id, boolean active) {
        securityService.ensureAdmin();

        EventConfig config = eventConfigRep.findById(id).orElseThrow(() -> new RecordNotFoundException("Тип события не найден"));
        EventConfig configBeforeChanges = new EventConfig(config);

        config.setEmail(active);
        eventConfigRep.save(config);

        serverLogService.logUpdate(configBeforeChanges, config);
    }

    @Transactional
    @Override
    public void setAppActive(Long id, boolean active) {
        securityService.ensureAdmin();

        EventConfig config = eventConfigRep.findById(id).orElseThrow(() -> new RecordNotFoundException("Тип события не найден"));
        EventConfig configBeforeChanges = new EventConfig(config);

        config.setApp(active);
        eventConfigRep.save(config);

        serverLogService.logUpdate(configBeforeChanges, config);
    }

    @Transactional
    @Override
    public void setBotActive(Long id, boolean active) {
        securityService.ensureAdmin();

        EventConfig config = eventConfigRep.findById(id).orElseThrow(() -> new RecordNotFoundException("Тип события не найден"));
        EventConfig configBeforeChanges = new EventConfig(config);

        config.setBot(active);
        eventConfigRep.save(config);

        serverLogService.logUpdate(configBeforeChanges, config);
    }

    @Transactional(readOnly = false)
    @Override
    public void updateAll(List<EventConfigDto> eventConfigs) {
        securityService.ensureAdmin();

        for (EventConfigDto dto : eventConfigs) {
            EventConfig eventConfig = eventConfigRep.findById(dto.getId())
                    .orElseThrow(() -> new RecordNotFoundException("Настройка не найдена"));
            EventConfig eventConfigBeforeChanges = new EventConfig(eventConfig);
            eventConfig.setEmail(dto.isEmail());
            eventConfig.setApp(dto.isApp());
            eventConfig.setBot(dto.isBot());
            eventConfig.setFrequency(dto.getFrequency());
            eventConfig.setThresholdValue(dto.getThresholdValue());

            eventConfigRep.save(eventConfig);
            serverLogService.logUpdate(eventConfigBeforeChanges, eventConfig);
        }
    }
}
