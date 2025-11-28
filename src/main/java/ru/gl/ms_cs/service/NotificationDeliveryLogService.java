package ru.gl.ms_cs.service;

import ru.gl.ms_cs.dto.notification.NotificationDeliveryLogDto;

import java.util.List;

public interface NotificationDeliveryLogService {

    List<NotificationDeliveryLogDto> getDeliveryLogsByEventId(Long eventId);
}
