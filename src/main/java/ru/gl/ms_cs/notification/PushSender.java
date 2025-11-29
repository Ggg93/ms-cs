package ru.gl.ms_cs.notification;

import org.springframework.stereotype.Component;
import ru.gl.ms_cs.dto.event.EventDto;
import ru.gl.ms_cs.dto.user.UserDto;
import ru.gl.ms_cs.enums.CommunicationChannelType;

@Component
public class PushSender implements ChannelSender {

    @Override
    public CommunicationChannelType getType() {
        return CommunicationChannelType.PUSH;
    }

    @Override
    public boolean send(EventDto event, UserDto user) {
        return false;
    }
}
