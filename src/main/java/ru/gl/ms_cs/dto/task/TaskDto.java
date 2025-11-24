package ru.gl.ms_cs.dto.task;

import ru.gl.ms_cs.dto.app.AppDto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class TaskDto {

    private Long id;
    private TaskTypeDto type;
    private TaskStatusDto status;
    private Long serverId;
    private String serverName;
    private Long userId;
    private String userLogin;
    private String additionalInfo;
    private LocalDate periodFrom;
    private LocalDate periodTo;
    private LocalDateTime created;
    private LocalDateTime done;
    private AppDto app;

    public TaskDto(
            Long id,
            TaskTypeDto type,
            TaskStatusDto status,
            Long serverId,
            String serverName,
            Long userId,
            String userLogin,
            String additionalInfo,
            LocalDate periodFrom,
            LocalDate periodTo,
            LocalDateTime created,
            LocalDateTime done,
            AppDto app) {
        this.id = id;
        this.type = type;
        this.status = status;
        this.serverId = serverId;
        this.serverName = serverName;
        this.userId = userId;
        this.userLogin = userLogin;
        this.additionalInfo = additionalInfo;
        this.periodFrom = periodFrom;
        this.periodTo = periodTo;
        this.created = created;
        this.done = done;
        this.app = app;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public TaskTypeDto getType() {
        return type;
    }

    public void setType(TaskTypeDto type) {
        this.type = type;
    }

    public TaskStatusDto getStatus() {
        return status;
    }

    public void setStatus(TaskStatusDto status) {
        this.status = status;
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

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getUserLogin() {
        return userLogin;
    }

    public void setUserLogin(String userLogin) {
        this.userLogin = userLogin;
    }

    public String getAdditionalInfo() {
        return additionalInfo;
    }

    public void setAdditionalInfo(String additionalInfo) {
        this.additionalInfo = additionalInfo;
    }

    public LocalDate getPeriodFrom() {
        return periodFrom;
    }

    public void setPeriodFrom(LocalDate periodFrom) {
        this.periodFrom = periodFrom;
    }

    public LocalDate getPeriodTo() {
        return periodTo;
    }

    public void setPeriodTo(LocalDate periodTo) {
        this.periodTo = periodTo;
    }

    public LocalDateTime getCreated() {
        return created;
    }

    public void setCreated(LocalDateTime created) {
        this.created = created;
    }

    public LocalDateTime getDone() {
        return done;
    }

    public void setDone(LocalDateTime done) {
        this.done = done;
    }

    public AppDto getApp() {
        return app;
    }

    public void setApp(AppDto app) {
        this.app = app;
    }
}
