package ru.gl.ms_cs.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ru.gl.ms_cs.entity.NotificationDeliveryLog;

import java.util.List;

public interface NotificationDeliveryLogRep extends JpaRepository<NotificationDeliveryLog, Long> {

    List<NotificationDeliveryLog> findAllByEvent_id(Long eventId);

    @Query("""
            SELECT ndl
            FROM NotificationDeliveryLog ndl
            WHERE ndl.attemptCount < :maxAttempts
                AND ndl.deliveryStatus = 'IN_PROGRESS'
            """)
    List<NotificationDeliveryLog> findAllForRetry(@Param("maxAttempts") Integer maxAttempts);

    @Query("""
            SELECT COUNT(logs)
            FROM NotificationDeliveryLog logs
            WHERE logs.event.id = :eventId
                AND logs.deliveryStatus = 'IN_PROGRESS'
            """)
    long countInProgressDeliveriesByEventId(@Param("eventId") Long eventId);
}
