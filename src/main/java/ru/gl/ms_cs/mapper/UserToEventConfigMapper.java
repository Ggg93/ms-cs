package ru.gl.ms_cs.mapper;

import org.springframework.stereotype.Component;
import ru.gl.ms_cs.dto.event.EventConfigDto;
import ru.gl.ms_cs.dto.user.UserDto;
import ru.gl.ms_cs.dto.user.UserToEventConfigDto;
import ru.gl.ms_cs.entity.UserToEventConfig;

@Component
public class UserToEventConfigMapper {

    private final UserMapper userMapper;
    private final EventConfigMapper eventConfigMapper;

    public UserToEventConfigMapper(UserMapper userMapper, EventConfigMapper eventConfigMapper) {
        this.userMapper = userMapper;
        this.eventConfigMapper = eventConfigMapper;
    }

    public UserToEventConfigDto toDto(UserToEventConfig entity) {

        UserDto user = userMapper.toDto(entity.getUser(), false);
        EventConfigDto eventConfig = eventConfigMapper.toDto(entity.getEventConfig());

        return new UserToEventConfigDto(
                entity.getId(),
                user,
                eventConfig,
                entity.getPushAllowed(),
                entity.getTelegramAllowed(),
                entity.getEmailAllowed()
        );
    }
}
