package ru.gl.ms_cs.mapper;

import org.springframework.stereotype.Component;
import ru.gl.ms_cs.dto.event.EventConfigDto;
import ru.gl.ms_cs.dto.event.EventTypeDto;
import ru.gl.ms_cs.entity.EventConfig;

@Component
public class EventConfigMapper {

    public EventConfigDto toDto(EventConfig config) {
        return new EventConfigDto(config.getId(),
                new EventTypeDto(config.getType().name(), config.getType().getDescription()),
                config.isEmail(),
                config.isApp(),
                config.isBot(),
                config.getFrequency(),
                config.getThresholdValue());
    }

}
