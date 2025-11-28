package ru.gl.ms_cs.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.gl.ms_cs.entity.NotificationDeliveryLog;

import java.util.List;

public interface NotificationDeliveryLogRep extends JpaRepository<NotificationDeliveryLog, Long> {

    List<NotificationDeliveryLog> findAllByEvent_id(Long eventId);
}
