package ru.gl.ms_cs.service;

import ru.gl.ms_cs.dto.notification.NotificationDeliveryLogDto;
import ru.gl.ms_cs.entity.Event;
import ru.gl.ms_cs.entity.User;
import ru.gl.ms_cs.enums.CommunicationChannelType;

import java.util.List;

public interface NotificationDeliveryLogService {

    List<NotificationDeliveryLogDto> getDeliveryLogsByEventId(Long eventId);

    void createNotificationDeliveryTask(Event event, User user, CommunicationChannelType channelType);
}
