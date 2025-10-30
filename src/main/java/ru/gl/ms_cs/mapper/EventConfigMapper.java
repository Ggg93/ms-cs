package ru.gl.ms_cs.mapper;

import org.springframework.stereotype.Component;
import ru.gl.ms_cs.dto.event.EventConfigDto;
import ru.gl.ms_cs.entity.EventConfig;

@Component
public class EventConfigMapper {

    public EventConfigDto toDto(EventConfig config) {
        return new EventConfigDto(config.getId(),
                config.getType(),
                config.isEmail(),
                config.isApp(),
                config.isBot());
    }

}
