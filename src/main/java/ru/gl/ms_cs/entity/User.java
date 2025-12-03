package ru.gl.ms_cs.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "role_id", nullable = false)
    private Role role;

    @Column(name = "long_name", nullable = false, length = 255)
    private String longName;

    @Column(name = "login", nullable = false, length = 50)
    private String login;

    @Column(name = "password", nullable = false, length = 255)
    private String password;

    @Column(name = "email", nullable = false, length = 255)
    private String email;

    @Column(name = "is_active")
    private boolean active;

    @Column(name = "push_allowed", nullable = false)
    private Boolean pushAllowed;

    @Column(name = "telegram_allowed", nullable = false)
    private Boolean telegramAllowed;

    @Column(name = "email_allowed", nullable = false)
    private Boolean emailAllowed;

    @Column(name = "telegram_authorized", nullable = false)
    private Boolean telegramAuthorized;

    @Column(name = "telegram_token", length = 255)
    private String telegramToken;

    @Column(name = "telegram_chat_id")
    private Long telegramChatId;

    @Column(name = "telegram_token_expires_at")
    private LocalDateTime telegramTokenExpiresAt;

    @Column(name = "push_token", length = 1024)
    private String pushToken;

    @Column(name = "push_token_updated_at")
    private LocalDateTime pushTokenUpdatedAt;

    public User() {
    }

    public User(User u) {
        this.id = u.getId();
        this.role = u.getRole();
        this.longName = u.getLongName();
        this.login = u.getLogin();
        this.password = u.getPassword();
        this.email = u.getEmail();
        this.active = u.isActive();
        this.pushAllowed = u.isPushAllowed();
        this.telegramAllowed = u.isTelegramAllowed();
        this.emailAllowed = u.isEmailAllowed();
        this.telegramAuthorized = u.getTelegramAuthorized();
        this.telegramToken = u.getTelegramToken();
        this.telegramChatId = u.getTelegramChatId();
        this.telegramTokenExpiresAt = u.getTelegramTokenExpiresAt();
        this.pushToken = u.getPushToken();
        this.pushTokenUpdatedAt = u.getPushTokenUpdatedAt();
    }

    public User(
            Long id,
            Role role,
            String longName,
            String login,
            String password,
            String email,
            boolean active,
            Boolean pushAllowed,
            Boolean telegramAllowed,
            Boolean emailAllowed,
            Boolean telegramAuthorized,
            String telegramToken,
            Long telegramChatId,
            LocalDateTime telegramTokenExpiresAt,
            String pushToken,
            LocalDateTime pushTokenUpdatedAt) {
        this.id = id;
        this.role = role;
        this.longName = longName;
        this.login = login;
        this.password = password;
        this.email = email;
        this.active = active;
        this.pushAllowed = pushAllowed;
        this.telegramAllowed = telegramAllowed;
        this.emailAllowed = emailAllowed;
        this.telegramAuthorized = telegramAuthorized;
        this.telegramToken = telegramToken;
        this.telegramChatId = telegramChatId;
        this.telegramTokenExpiresAt = null;
        this.pushToken = pushToken;
        this.pushTokenUpdatedAt = pushTokenUpdatedAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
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

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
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

    public LocalDateTime getTelegramTokenExpiresAt() {
        return telegramTokenExpiresAt;
    }

    public void setTelegramTokenExpiresAt(LocalDateTime telegramTokenExpiresAt) {
        this.telegramTokenExpiresAt = telegramTokenExpiresAt;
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

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return Objects.equals(id, user.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", longName='" + longName + '\'' +
                ", email='" + email + '\'' +
                ", login='" + login + '\'' +
                '}';
    }
}
