package ru.gl.ms_cs.dto.user;

public class UserToEventConfigFlagsBoxDto {

    private Long userId;
    private Long eventConfigId;
    private Boolean pushAllowed;
    private Boolean telegramAllowed;
    private Boolean emailAllowed;

    public UserToEventConfigFlagsBoxDto(Long userId, Long eventConfigId, Boolean pushAllowed, Boolean telegramAllowed, Boolean emailAllowed) {
        this.userId = userId;
        this.eventConfigId = eventConfigId;
        this.pushAllowed = pushAllowed;
        this.telegramAllowed = telegramAllowed;
        this.emailAllowed = emailAllowed;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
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

    public Long getEventConfigId() {
        return eventConfigId;
    }

    public void setEventConfigId(Long eventConfigId) {
        this.eventConfigId = eventConfigId;
    }
}
