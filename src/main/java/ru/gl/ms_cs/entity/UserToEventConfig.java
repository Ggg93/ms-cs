package ru.gl.ms_cs.entity;

import jakarta.persistence.*;

import java.util.Objects;

@Entity
@Table(name = "users_to_event_configs")
public class UserToEventConfig {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "event_config_id", nullable = false)
    private EventConfig eventConfig;

    @Column(name = "push_allowed", nullable = false)
    private Boolean pushAllowed;

    @Column(name = "telegram_allowed", nullable = false)
    private Boolean telegramAllowed;

    @Column(name = "email_allowed", nullable = false)
    private Boolean emailAllowed;

    public UserToEventConfig() {
    }

    public UserToEventConfig(
            Long id,
            User user,
            EventConfig eventConfig,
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

    public UserToEventConfig(UserToEventConfig e) {
        this.id = e.id;
        this.user = e.user;
        this.eventConfig = e.eventConfig;
        this.pushAllowed = e.pushAllowed;
        this.telegramAllowed = e.telegramAllowed;
        this.emailAllowed = e.emailAllowed;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public EventConfig getEventConfig() {
        return eventConfig;
    }

    public void setEventConfig(EventConfig eventConfig) {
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

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof UserToEventConfig that)) return false;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "UserToEventConfig{" +
                "id=" + id +
                '}';
    }
}
