package ru.gl.ms_cs.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import ru.gl.ms_cs.enums.EventType;

import java.util.Objects;

@Entity
@Table(name = "event_configs")
public class EventConfig {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false)
    private EventType type;

    @Column(name = "sent_via_email")
    private boolean email;

    @Column(name = "sent_via_app")
    private boolean app;

    @Column(name = "sent_via_bot")
    private boolean bot;

    @Column(name = "frequency_minutes")
    @Min(0)
    @Max(1440)
    private Integer frequency;

    @Min(0)
    @Max(99)
    @Column(name = "threshold_value")
    private Integer thresholdValue;

    public EventConfig() {
    }

    public EventConfig(EventConfig e) {
        this.id = e.id;
        this.type = e.type;
        this.email = e.email;
        this.app = e.app;
        this.bot = e.bot;
        this.frequency = e.frequency;
        this.thresholdValue = e.thresholdValue;
    }

    public EventConfig(
            Long id,
            EventType type,
            boolean email,
            boolean app,
            boolean bot,
            Integer frequency,
            Integer thresholdValue) {
        this.id = id;
        this.type = type;
        this.email = email;
        this.app = app;
        this.bot = bot;
        this.frequency = frequency;
        this.thresholdValue = thresholdValue;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public EventType getType() {
        return type;
    }

    public void setType(EventType type) {
        this.type = type;
    }

    public boolean isEmail() {
        return email;
    }

    public void setEmail(boolean email) {
        this.email = email;
    }

    public boolean isApp() {
        return app;
    }

    public void setApp(boolean app) {
        this.app = app;
    }

    public boolean isBot() {
        return bot;
    }

    public void setBot(boolean bot) {
        this.bot = bot;
    }

    public Integer getFrequency() {
        return frequency;
    }

    public void setFrequency(Integer frequency) {
        this.frequency = frequency;
    }

    public Integer getThresholdValue() {
        return thresholdValue;
    }

    public void setThresholdValue(Integer thresholdValue) {
        this.thresholdValue = thresholdValue;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        EventConfig that = (EventConfig) o;
        return email == that.email && app == that.app && bot == that.bot && Objects.equals(id, that.id) && type == that.type;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "EventConfig{" +
                "id=" + id +
                ", type=" + type +
                ", email=" + email +
                ", app=" + app +
                ", bot=" + bot +
                '}';
    }
}
