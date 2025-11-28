package ru.gl.ms_cs.dto.notification;

import ru.gl.ms_cs.dto.event.EventDto;
import ru.gl.ms_cs.dto.user.UserDto;
import ru.gl.ms_cs.enums.CommunicationChannelType;
import ru.gl.ms_cs.enums.NotificationDeliveryStatus;

import java.time.LocalDateTime;

public class NotificationDeliveryLogDto {

    private Long id;
    private EventDto event;
    private UserDto user;
    private CommunicationChannelType channelType;
    private LocalDateTime lastAttemptAt;
    private Integer attemptCount;
    private NotificationDeliveryStatus deliveryStatus;

    public NotificationDeliveryLogDto(
            Long id,
            EventDto event,
            UserDto user,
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

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public EventDto getEvent() {
        return event;
    }

    public void setEvent(EventDto event) {
        this.event = event;
    }

    public UserDto getUser() {
        return user;
    }

    public void setUser(UserDto user) {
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
}
