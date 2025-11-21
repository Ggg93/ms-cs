package ru.gl.ms_cs.dto.event;

import java.time.LocalDateTime;

public class EventDto {

    private Long id;
    private EventTypeDto type;
    private Long serverId;
    private String serverName;
    private LocalDateTime created;
    private boolean sent;
    private String appCode;
    private String appName;
    private String note;

    public EventDto() {
    }

    public EventDto(
            Long id,
            EventTypeDto type,
            Long serverId,
            String serverName,
            LocalDateTime created,
            boolean sent,
            String appCode,
            String appName,
            String note) {
        this.id = id;
        this.type = type;
        this.serverId = serverId;
        this.serverName = serverName;
        this.created = created;
        this.sent = sent;
        this.appCode = appCode;
        this.appName = appName;
        this.note = note;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public EventTypeDto getType() {
        return type;
    }

    public void setType(EventTypeDto type) {
        this.type = type;
    }

    public Long getServerId() {
        return serverId;
    }

    public void setServerId(Long serverId) {
        this.serverId = serverId;
    }

    public String getServerName() {
        return serverName;
    }

    public void setServerName(String serverName) {
        this.serverName = serverName;
    }

    public LocalDateTime getCreated() {
        return created;
    }

    public void setCreated(LocalDateTime created) {
        this.created = created;
    }

    public boolean isSent() {
        return sent;
    }

    public void setSent(boolean sent) {
        this.sent = sent;
    }

    public String getAppCode() {
        return appCode;
    }

    public void setAppCode(String appCode) {
        this.appCode = appCode;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public String getAppName() {
        return appName;
    }

    public void setAppName(String appName) {
        this.appName = appName;
    }
}
