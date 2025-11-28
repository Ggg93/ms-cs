package ru.gl.ms_cs.mapper;

import org.springframework.stereotype.Component;
import ru.gl.ms_cs.dto.event.EventDto;
import ru.gl.ms_cs.dto.notification.NotificationDeliveryLogDto;
import ru.gl.ms_cs.dto.user.UserDto;
import ru.gl.ms_cs.entity.NotificationDeliveryLog;

@Component
public class NotificationDeliveryLogMapper {

    private final EventMapper eventMapper;
    private final UserMapper userMapper;

    public NotificationDeliveryLogMapper(EventMapper eventMapper, UserMapper userMapper) {
        this.eventMapper = eventMapper;
        this.userMapper = userMapper;
    }

    public NotificationDeliveryLogDto toDto(NotificationDeliveryLog e) {

        EventDto event = eventMapper.toDto(e.getEvent());
        UserDto user = userMapper.toDto(e.getUser(), false);

        return new NotificationDeliveryLogDto(
                e.getId(),
                event,
                user,
                e.getChannelType(),
                e.getLastAttemptAt(),
                e.getAttemptCount(),
                e.getDeliveryStatus()
        );
    }
}
