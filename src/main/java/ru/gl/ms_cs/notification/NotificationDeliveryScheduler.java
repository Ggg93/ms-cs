package ru.gl.ms_cs.notification;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import ru.gl.ms_cs.entity.User;
import ru.gl.ms_cs.enums.CommunicationChannelType;
import ru.gl.ms_cs.service.NotificationDeliveryLogService;
import ru.gl.ms_cs.service.UserService;
import ru.gl.ms_cs.service.UserToEventConfigService;
import ru.gl.ms_cs.util.DeliveryBox;

import java.util.Set;
import java.util.concurrent.BlockingDeque;
import java.util.concurrent.LinkedBlockingDeque;

@Component
public class NotificationDeliveryScheduler {

    private static final Logger log = LoggerFactory.getLogger(NotificationDeliveryScheduler.class);
    private final BlockingDeque<DeliveryBox> queue = new LinkedBlockingDeque<>();
    private final UserService userService;
    private final NotificationDeliveryLogService deliveryService;
    private final UserToEventConfigService userToEventConfigService;

    public NotificationDeliveryScheduler(
            UserService userService,
            NotificationDeliveryLogService deliveryService,
            UserToEventConfigService userToEventConfigService) {
        this.userService = userService;
        this.deliveryService = deliveryService;
        this.userToEventConfigService = userToEventConfigService;
    }

    @Scheduled(
            initialDelayString = "5000",
            fixedRateString = "#{T(java.lang.Long).parseLong(@environment.getProperty('notification.delivery.scheduler.fixed.delay.seconds')) * 1000}"
    )
    @Transactional
    public void process() {
//        log.info("Запущена процедура отправки уведомлений");
        DeliveryBox deliveryBox = queue.poll();
        if (deliveryBox == null) return;

        for (User user : deliveryBox.getUsers()) {

            Set<CommunicationChannelType> allowedByUserChannelsByEvent = userToEventConfigService
                    .getAllowedByUserChannelsByEvent(deliveryBox.getEvent().getId(), user.getId());

            for (CommunicationChannelType channel : allowedByUserChannelsByEvent) {
                deliveryService.createNotificationDeliveryTask(deliveryBox.getEvent(), user, channel);
            }
        }
    }

    public void submit(DeliveryBox deliveryBox) {
        log.info("Событие N{} добавлено в очередь на отправку уведомлений", deliveryBox.getEvent().getId());
        queue.offer(deliveryBox);
    }
}
