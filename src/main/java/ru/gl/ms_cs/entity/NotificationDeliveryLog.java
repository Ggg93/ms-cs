package ru.gl.ms_cs.entity;

import jakarta.persistence.*;
import ru.gl.ms_cs.enums.CommunicationChannelType;
import ru.gl.ms_cs.enums.NotificationDeliveryStatus;

import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "notification_delivery_logs")
public class NotificationDeliveryLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "event_id", nullable = false)
    private Event event;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Enumerated(EnumType.STRING)
    @Column(name = "channel_type", nullable = false)
    private CommunicationChannelType channelType;

    @Column(name = "last_attempt_at")
    private LocalDateTime lastAttemptAt;

    @Column(name = "attempt_count")
    private Integer attemptCount = 0;

    @Enumerated(EnumType.STRING)
    @Column(name = "delivery_status", nullable = false)
    private NotificationDeliveryStatus deliveryStatus;

    public NotificationDeliveryLog() {
    }

    public NotificationDeliveryLog(
            Long id,
            Event event,
            User user,
            CommunicationChannelType channelType,
            LocalDateTime lastAttemptAt,
            Integer attemptCount,
            NotificationDeliveryStatus deliveryStatus) {
        this.id = id;
        this.event = event;
        this.user = user;
        this.channelType = channelType;
        this.lastAttemptAt = lastAttemptAt;
        this.attemptCount = attemptCount;
        this.deliveryStatus = deliveryStatus;
    }

    public NotificationDeliveryLog(NotificationDeliveryLog e) {
        this.id = e.getId();
        this.event = e.getEvent();
        this.user = e.getUser();
        this.channelType = e.getChannelType();
        this.lastAttemptAt = e.getLastAttemptAt();
        this.attemptCount = e.getAttemptCount();
        this.deliveryStatus = e.getDeliveryStatus();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Event getEvent() {
        return event;
    }

    public void setEvent(Event event) {
        this.event = event;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public CommunicationChannelType getChannelType() {
        return channelType;
    }

    public void setChannelType(CommunicationChannelType channelType) {
        this.channelType = channelType;
    }

    public LocalDateTime getLastAttemptAt() {
        return lastAttemptAt;
    }

    public void setLastAttemptAt(LocalDateTime lastAttemptAt) {
        this.lastAttemptAt = lastAttemptAt;
    }

    public Integer getAttemptCount() {
        return attemptCount;
    }

    public void setAttemptCount(Integer attemptCount) {
        this.attemptCount = attemptCount;
    }

    public NotificationDeliveryStatus getDeliveryStatus() {
        return deliveryStatus;
    }

    public void setDeliveryStatus(NotificationDeliveryStatus deliveryStatus) {
        this.deliveryStatus = deliveryStatus;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof NotificationDeliveryLog that)) return false;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "NotificationDeliveryLog{" +
                "id=" + id +
                ", channelType=" + channelType +
                ", lastAttemptAt=" + lastAttemptAt +
                ", attemptCount=" + attemptCount +
                ", deliveryStatus=" + deliveryStatus +
                '}';
    }
}
