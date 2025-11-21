package ru.gl.ms_cs.dto.agent;

import java.time.LocalDateTime;

public class HeartbeatResponse {

    private Long checks = 0L;
    private Long events = 0L;
    private LocalDateTime lastConfigReceived = null;

    public HeartbeatResponse() {
    }

    public Long getChecks() {
        return checks;
    }

    public void setChecks(Long checks) {
        this.checks = checks;
    }

    public Long getEvents() {
        return events;
    }

    public void setEvents(Long events) {
        this.events = events;
    }

    public LocalDateTime getLastConfigReceived() {
        return lastConfigReceived;
    }

    public void setLastConfigReceived(LocalDateTime lastConfigReceived) {
        this.lastConfigReceived = lastConfigReceived;
    }

    @Override
    public String toString() {
        return "HeartbeatResponse{" +
                "checks=" + checks +
                ", events=" + events +
                ", lastConfigReceived=" + lastConfigReceived +
                '}';
    }
}
