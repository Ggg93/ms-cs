package ru.gl.ms_cs.dto.user;

import ru.gl.ms_cs.dto.event.EventConfigDto;

public class UserToEventConfigDto {

    private Long id;
    private UserDto user;
    private EventConfigDto eventConfig;
    private Boolean pushAllowed;
    private Boolean telegramAllowed;
    private Boolean emailAllowed;

    public UserToEventConfigDto(
            Long id,
            UserDto user,
            EventConfigDto eventConfig,
            Boolean pushAllowed,
            Boolean telegramAllowed,
            Boolean emailAllowed) {
        this.id = id;
        this.user = user;
        this.eventConfig = eventConfig;
        this.pushAllowed = pushAllowed;
        this.telegramAllowed = telegramAllowed;
        this.emailAllowed = emailAllowed;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public UserDto getUser() {
        return user;
    }

    public void setUser(UserDto user) {
        this.user = user;
    }

    public EventConfigDto getEventConfig() {
        return eventConfig;
    }

    public void setEventConfig(EventConfigDto eventConfig) {
        this.eventConfig = eventConfig;
    }

    public Boolean getPushAllowed() {
        return pushAllowed;
    }

    public void setPushAllowed(Boolean pushAllowed) {
        this.pushAllowed = pushAllowed;
    }

    public Boolean getTelegramAllowed() {
        return telegramAllowed;
    }

    public void setTelegramAllowed(Boolean telegramAllowed) {
        this.telegramAllowed = telegramAllowed;
    }

    public Boolean getEmailAllowed() {
        return emailAllowed;
    }

    public void setEmailAllowed(Boolean emailAllowed) {
        this.emailAllowed = emailAllowed;
    }
}
