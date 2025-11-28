package ru.gl.ms_cs.controller.notification;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.gl.ms_cs.dto.notification.NotificationDeliveryLogDto;
import ru.gl.ms_cs.service.NotificationDeliveryLogService;

import java.util.List;

@RestController
@RequestMapping("/api/delivery")
public class NotificationDeliveryLogController {

    private static final Logger log = LoggerFactory.getLogger(NotificationDeliveryLogController.class);
    private final NotificationDeliveryLogService notificationService;

    public NotificationDeliveryLogController(NotificationDeliveryLogService notificationService) {
        this.notificationService = notificationService;
    }

    @GetMapping("/getDeliveryLogs/{eventId}")
    public ResponseEntity<List<NotificationDeliveryLogDto>> getDeliveryLogs(@PathVariable Long eventId) {
        log.info("getDeliveryLogs: eventId={}", eventId);
        List<NotificationDeliveryLogDto> events = notificationService.getDeliveryLogsByEventId(eventId);
        return ResponseEntity.ok(events);
    }
}
