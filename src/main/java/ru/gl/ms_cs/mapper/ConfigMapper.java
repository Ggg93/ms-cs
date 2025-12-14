package ru.gl.ms_cs.mapper;

import org.springframework.stereotype.Component;
import ru.gl.ms_cs.dto.config.ConfigDto;
import ru.gl.ms_cs.entity.Config;
import ru.gl.ms_cs.enums.ConfigType;

@Component
public class ConfigMapper {

    public ConfigDto toDto(Config config) {
        return new ConfigDto(
                config.getId(),
                config.getKey(),
                config.isHidden() ? "" : config.getValue(),
                config.getDescription(),
                config.isHidden(),
                ConfigType.getValueByKey(config.getKey()).getValueType());
    }

}
