package ru.gl.ms_cs.notification;

import ru.gl.ms_cs.dto.event.EventDto;
import ru.gl.ms_cs.dto.user.UserDto;
import ru.gl.ms_cs.enums.CommunicationChannelType;

public interface ChannelSender {

    CommunicationChannelType getType();

    boolean send(EventDto event, UserDto user);
}
