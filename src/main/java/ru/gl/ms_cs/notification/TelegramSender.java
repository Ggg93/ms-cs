package ru.gl.ms_cs.notification;

import org.springframework.stereotype.Component;
import ru.gl.ms_cs.dto.event.EventDto;
import ru.gl.ms_cs.dto.user.UserDto;
import ru.gl.ms_cs.enums.CommunicationChannelType;

@Component
public class TelegramSender implements ChannelSender {

    @Override
    public CommunicationChannelType getType() {
        return CommunicationChannelType.TELEGRAM;
    }

    @Override
    public boolean send(EventDto event, UserDto user) {
        return false;
    }
}
