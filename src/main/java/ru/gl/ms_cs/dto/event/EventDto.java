package ru.gl.ms_cs.dto.event;

import java.time.LocalDateTime;

public class EventDto {

    private Long id;
    private EventTypeDto type;
    private Long serverId;
    private String serverName;
    private LocalDateTime created;
    private boolean sent;

    public EventDto(
            Long id,
            EventTypeDto type,
            Long serverId,
            String serverName,
            LocalDateTime created,
            boolean sent) {
        this.id = id;
        this.type = type;
        this.serverId = serverId;
        this.serverName = serverName;
        this.created = created;
        this.sent = sent;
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
}
