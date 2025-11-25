package ru.gl.ms_cs.dto.agent;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class HeartbeatResponse {

    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm");
    private Integer windowMinutes = 0;
    private Long checks = 0L;
    private Long events = 0L;
    private Long tasks = 0L;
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

    public Long getTasks() {
        return tasks;
    }

    public void setTasks(Long tasks) {
        this.tasks = tasks;
    }

    public LocalDateTime getLastConfigReceived() {
        return lastConfigReceived;
    }

    public String getLastConfigReceivedFormatted() {
        return lastConfigReceived.format(DATE_TIME_FORMATTER);
    }

    public void setLastConfigReceived(LocalDateTime lastConfigReceived) {
        this.lastConfigReceived = lastConfigReceived;
    }

    public Integer getWindowMinutes() {
        return windowMinutes;
    }

    public void setWindowMinutes(Integer windowMinutes) {
        this.windowMinutes = windowMinutes;
    }

    @Override
    public String toString() {
        return "HeartbeatResponse{" +
                "windowMinutes=" + windowMinutes +
                ", checks=" + checks +
                ", events=" + events +
                ", tasks=" + tasks +
                ", lastConfigReceived=" + lastConfigReceived +
                '}';
    }
}
