package ru.gl.ms_cs.notification;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.gl.ms_cs.dto.event.EventDto;
import ru.gl.ms_cs.dto.user.UserDto;
import ru.gl.ms_cs.entity.NotificationDeliveryLog;
import ru.gl.ms_cs.enums.CommunicationChannelType;
import ru.gl.ms_cs.enums.NotificationDeliveryStatus;
import ru.gl.ms_cs.mapper.EventMapper;
import ru.gl.ms_cs.mapper.UserMapper;
import ru.gl.ms_cs.repository.NotificationDeliveryLogRep;
import ru.gl.ms_cs.service.ConfigService;
import ru.gl.ms_cs.service.EventService;
import ru.gl.ms_cs.service.ServerLogService;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class DeliveryAttemptProcessor {

    private static final Logger log = LoggerFactory.getLogger(DeliveryAttemptProcessor.class);
    private final ConfigService configService;
    private final Map<CommunicationChannelType, ChannelSender> senders;
    private final NotificationDeliveryLogRep notificationDeliveryLogRep;
    private final EventService eventService;
    private final ServerLogService serverLogService;
    private final EventMapper eventMapper;
    private final UserMapper userMapper;

    public DeliveryAttemptProcessor(
            ConfigService configService,
            Set<ChannelSender> senders,
            NotificationDeliveryLogRep notificationDeliveryLogRep,
            EventService eventService,
            ServerLogService serverLogService,
            EventMapper eventMapper,
            UserMapper userMapper) {
        this.senders = senders.stream()
                .collect(Collectors.toMap(ChannelSender::getType, s -> s));

        this.configService = configService;
        this.notificationDeliveryLogRep = notificationDeliveryLogRep;
        this.eventService = eventService;
        this.serverLogService = serverLogService;
        this.eventMapper = eventMapper;
        this.userMapper = userMapper;
    }

    @Transactional
    public void process(NotificationDeliveryLog deliveryLog, Integer maxAttempts) {

        NotificationDeliveryLog deliveryLogBeforeChanges = new NotificationDeliveryLog(deliveryLog);

        ChannelSender sender = senders.get(deliveryLog.getChannelType());

        EventDto event = eventMapper.toDto(deliveryLog.getEvent());
        UserDto user = userMapper.toDto(deliveryLog.getUser(), false);
        user.setPushToken(deliveryLog.getUser().getPushToken());

        boolean sentSuccessfull = sender.send(event, user);

        deliveryLog.setLastAttemptAt(LocalDateTime.now());
        deliveryLog.setAttemptCount(deliveryLog.getAttemptCount() + 1);

        if (sentSuccessfull) {
            deliveryLog.setDeliveryStatus(NotificationDeliveryStatus.SENT);
        } else if (deliveryLog.getAttemptCount() >= maxAttempts) {
            deliveryLog.setDeliveryStatus(NotificationDeliveryStatus.FAILED);
        } else {
            deliveryLog.setDeliveryStatus(NotificationDeliveryStatus.IN_PROGRESS);
        }

        notificationDeliveryLogRep.save(deliveryLog);
        serverLogService.logUpdate(deliveryLogBeforeChanges, deliveryLog);
        log.info("Отправка уведомлений N{} переведена в статус {}, попытка {}/{}",
                deliveryLog.getId(),
                deliveryLog.getDeliveryStatus(),
                deliveryLog.getAttemptCount(),
                maxAttempts);

        // проверяем: если закончили все отправки, то помечаем event как завершивший процедуру отправок
        Long eventId = deliveryLog.getEvent().getId();
        long inProgressDeliveries = notificationDeliveryLogRep.countInProgressDeliveriesByEventId(eventId);
        if (inProgressDeliveries == 0) {
            eventService.markEventDeliveryCompleted(eventId);
        }
    }
}
