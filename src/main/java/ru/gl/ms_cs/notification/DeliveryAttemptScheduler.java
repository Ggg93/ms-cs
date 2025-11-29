package ru.gl.ms_cs.scheduler;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import ru.gl.ms_cs.entity.NotificationDeliveryLog;
import ru.gl.ms_cs.enums.ConfigType;
import ru.gl.ms_cs.notification.DeliveryAttemptProcessor;
import ru.gl.ms_cs.repository.NotificationDeliveryLogRep;
import ru.gl.ms_cs.service.ConfigService;

import java.util.List;

@Component
public class DeliveryAttemptScheduler {

    private final ConfigService configService;
    private final NotificationDeliveryLogRep logRep;
    private final DeliveryAttemptProcessor deliveryProcessor;

    public DeliveryAttemptScheduler(ConfigService configService, NotificationDeliveryLogRep logRep, DeliveryAttemptProcessor deliveryProcessor) {
        this.configService = configService;
        this.logRep = logRep;
        this.deliveryProcessor = deliveryProcessor;
    }

    @Scheduled(
            initialDelayString = "5000",
            fixedRateString = "#{T(java.lang.Long).parseLong(@environment.getProperty('notification.attempt.scheduler.fixed.delay.seconds')) * 1000}"
    )
    @Transactional
    public void processDeliveryAttempts() {
        Integer maxAttempts = configService.getIntValue(ConfigType.NOTIFICATION_DELIVERY_ATTEMPTS_LIMIT.getKey());
        List<NotificationDeliveryLog> deliveriesInQueue = logRep.findAllForRetry(maxAttempts);

        for (NotificationDeliveryLog delivery : deliveriesInQueue) {
            deliveryProcessor.process(delivery, maxAttempts);
        }
    }
}
