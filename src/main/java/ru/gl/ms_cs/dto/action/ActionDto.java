package ru.gl.ms_cs.dto.action;

import ru.gl.ms_cs.enums.ActionType;

import java.time.LocalDateTime;

public class ActionDto {

    private Long id;
    private ActionType type;
    private Long serverId;
    private Integer frequency;
    private boolean active;
    private String additionalInfo;
    private LocalDateTime created;
    private LocalDateTime lastRun;

    public ActionDto(Long id, ActionType type, Long serverId, Integer frequency, boolean active, String additionalInfo, LocalDateTime created, LocalDateTime lastRun) {
        this.id = id;
        this.type = type;
        this.serverId = serverId;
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

    public Long getServerId() {
        return serverId;
    }

    public void setServerId(Long serverId) {
        this.serverId = serverId;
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

    public String getAdditionalInfo() {
        return additionalInfo;
    }

    public void setAdditionalInfo(String additionalInfo) {
        this.additionalInfo = additionalInfo;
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
}
