package ru.gl.ms_cs.mapper;

import org.springframework.stereotype.Component;
import ru.gl.ms_cs.dto.config.ConfigDto;
import ru.gl.ms_cs.entity.Config;

@Component
public class ConfigMapper {

    public ConfigDto toDto(Config config) {
        return new ConfigDto(
                config.getId(),
                config.getKey(),
                config.getValue(),
                config.getDescription(),
                config.isHidden());
    }

}
