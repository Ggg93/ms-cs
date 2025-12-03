package ru.gl.ms_cs.dto.user;

import java.time.LocalDateTime;

public class UserDto {
    private Long id;
    private String login;
    private String longName;
    private String email;
    private String password;
    private boolean active;
    private String roleName;
    private boolean pushAllowed;
    private boolean telegramAllowed;
    private boolean emailAllowed;
    private Boolean telegramAuthorized;
    private String telegramToken;
    private Long telegramChatId;
    private String pushToken;
    private LocalDateTime pushTokenUpdatedAt;

    public UserDto() {
    }

    public UserDto(
            Long id,
            String login,
            String longName,
            String email,
            String password,
            Boolean active,
            String roleName,
            Boolean pushAllowed,
            Boolean telegramAllowed,
            Boolean emailAllowed,
            Boolean telegramAuthorized,
            String telegramToken,
            Long telegramChatId,
            String pushToken,
            LocalDateTime pushTokenUpdatedAt) {
        this.id = id;
        this.login = login;
        this.longName = longName;
        this.email = email;
        this.password = password;
        this.active = active;
        this.roleName = roleName;
        this.pushAllowed = pushAllowed;
        this.telegramAllowed = telegramAllowed;
        this.emailAllowed = emailAllowed;
        this.telegramAuthorized = telegramAuthorized;
        this.telegramToken = telegramToken;
        this.telegramChatId = telegramChatId;
        this.pushToken = pushToken;
        this.pushTokenUpdatedAt = pushTokenUpdatedAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getLongName() {
        return longName;
    }

    public void setLongName(String longName) {
        this.longName = longName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public String getRoleName() {
        return roleName;
    }

    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Boolean isPushAllowed() {
        return pushAllowed;
    }

    public void setPushAllowed(Boolean pushAllowed) {
        this.pushAllowed = pushAllowed;
    }

    public Boolean isTelegramAllowed() {
        return telegramAllowed;
    }

    public void setTelegramAllowed(Boolean telegramAllowed) {
        this.telegramAllowed = telegramAllowed;
    }

    public Boolean isEmailAllowed() {
        return emailAllowed;
    }

    public void setEmailAllowed(Boolean emailAllowed) {
        this.emailAllowed = emailAllowed;
    }

    public Boolean getTelegramAuthorized() {
        return telegramAuthorized;
    }

    public void setTelegramAuthorized(Boolean telegramAuthorized) {
        this.telegramAuthorized = telegramAuthorized;
    }

    public String getTelegramToken() {
        return telegramToken;
    }

    public void setTelegramToken(String telegramToken) {
        this.telegramToken = telegramToken;
    }

    public Long getTelegramChatId() {
        return telegramChatId;
    }

    public void setTelegramChatId(Long telegramChatId) {
        this.telegramChatId = telegramChatId;
    }

    public String getPushToken() {
        return pushToken;
    }

    public void setPushToken(String pushToken) {
        this.pushToken = pushToken;
    }

    public LocalDateTime getPushTokenUpdatedAt() {
        return pushTokenUpdatedAt;
    }

    public void setPushTokenUpdatedAt(LocalDateTime pushTokenUpdatedAt) {
        this.pushTokenUpdatedAt = pushTokenUpdatedAt;
    }
}
