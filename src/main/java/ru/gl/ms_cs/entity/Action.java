package ru.gl.ms_cs.entity;

import jakarta.persistence.*;
import ru.gl.ms_cs.entity.common.ServerRelated;
import ru.gl.ms_cs.enums.ActionType;

import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "actions")
public class Action implements ServerRelated {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false)
    private ActionType type;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "server_id", nullable = false)
    private Server server;

    @Column(name = "freq_minutes", nullable = false)
    private Integer frequency;

    @Column(name = "is_active")
    private boolean active;

    @Column(name = "additional_info")
    private String additionalInfo;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime created;

    @Column(name = "last_run_at")
    private LocalDateTime lastRun;

    public Action() {
    }

    public Action(Action a) {
        this.id = a.id;
        this.type = a.type;
        this.server = a.server;
        this.frequency = a.frequency;
        this.active = a.active;
        this.additionalInfo = a.additionalInfo;
        this.created = a.created;
        this.lastRun = a.lastRun;
    }

    public Action(Long id, ActionType type, Server server, Integer frequency, boolean active, String additionalInfo, LocalDateTime created, LocalDateTime lastRun) {
        this.id = id;
        this.type = type;
        this.server = server;
        this.frequency = frequency;
        this.active = active;
        this.additionalInfo = additionalInfo;
        this.created = created;
        this.lastRun = lastRun;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public ActionType getType() {
        return type;
    }

    public void setType(ActionType type) {
        this.type = type;
    }

    public Server getServer() {
        return server;
    }

    public void setServer(Server server) {
        this.server = server;
    }

    public Integer getFrequency() {
        return frequency;
    }

    public void setFrequency(Integer frequency) {
        this.frequency = frequency;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public LocalDateTime getCreated() {
        return created;
    }

    public void setCreated(LocalDateTime created) {
        this.created = created;
    }

    public LocalDateTime getLastRun() {
        return lastRun;
    }

    public void setLastRun(LocalDateTime lastRun) {
        this.lastRun = lastRun;
    }

    public String getAdditionalInfo() {
        return additionalInfo;
    }

    public void setAdditionalInfo(String additionalInfo) {
        this.additionalInfo = additionalInfo;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Action action = (Action) o;
        return Objects.equals(id, action.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "Action{" +
                "id=" + id +
                ", type=" + type +
                ", server=" + server +
                '}';
    }
}
