package ru.gl.ms_cs.service.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import ru.gl.ms_cs.dto.notification.NotificationDeliveryLogDto;
import ru.gl.ms_cs.entity.Event;
import ru.gl.ms_cs.entity.NotificationDeliveryLog;
import ru.gl.ms_cs.entity.User;
import ru.gl.ms_cs.enums.CommunicationChannelType;
import ru.gl.ms_cs.enums.NotificationDeliveryStatus;
import ru.gl.ms_cs.exception.RecordNotFoundException;
import ru.gl.ms_cs.mapper.NotificationDeliveryLogMapper;
import ru.gl.ms_cs.repository.EventRep;
import ru.gl.ms_cs.repository.NotificationDeliveryLogRep;
import ru.gl.ms_cs.service.NotificationDeliveryLogService;
import ru.gl.ms_cs.service.ServerLogService;

import java.util.List;

@Service
public class NotificationDeliveryLogServiceImpl implements NotificationDeliveryLogService {

    private static final Logger log = LoggerFactory.getLogger(NotificationDeliveryLogServiceImpl.class);
    private final EventRep eventRep;
    private final NotificationDeliveryLogRep notificationDeliveryLogRep;
    private final NotificationDeliveryLogMapper notificationDeliveryLogMapper;
    private final ServerLogService serverLogService;

    public NotificationDeliveryLogServiceImpl(
            EventRep eventRep,
            NotificationDeliveryLogRep notificationDeliveryLogRep,
            NotificationDeliveryLogMapper notificationDeliveryLogMapper,
            ServerLogService serverLogService) {
        this.eventRep = eventRep;
        this.notificationDeliveryLogRep = notificationDeliveryLogRep;
        this.notificationDeliveryLogMapper = notificationDeliveryLogMapper;
        this.serverLogService = serverLogService;
    }

    @Override
    public List<NotificationDeliveryLogDto> getDeliveryLogsByEventId(Long eventId) {

        // проверка, что событие существует
        eventRep.findById(eventId).orElseThrow(() -> new RecordNotFoundException("Событие не найдено"));

        // получаем логи доставок
        List<NotificationDeliveryLogDto> deliveries = notificationDeliveryLogRep.findAllByEvent_id(eventId)
                .stream()
                .map(notificationDeliveryLogMapper::toDto)
                .toList();

        log.info("По событию N{} найдено операций отправок: {}", eventId, deliveries.size());
        return deliveries;
    }

    @Override
    public void createNotificationDeliveryTask(Event event, User user, CommunicationChannelType channelType) {
        NotificationDeliveryLog delivery = new NotificationDeliveryLog();
        delivery.setUser(user);
        delivery.setEvent(event);
        delivery.setChannelType(channelType);
        delivery.setDeliveryStatus(NotificationDeliveryStatus.IN_PROGRESS);

        notificationDeliveryLogRep.save(delivery);
        log.info("Задача рассылки уведомлений N{} успешно создана", delivery.getId());
        serverLogService.logCreation(delivery);
    }
}
