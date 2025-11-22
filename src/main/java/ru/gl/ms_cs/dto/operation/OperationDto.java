package ru.gl.ms_cs.dto.operation;

import java.time.LocalDateTime;

public class OperationDto {

    private Long id;
    private OperationTypeDto type;
    private Long fk;
    private Long serverId;
    private String serverName;
    private Long userId;
    private String userLogin;
    private LocalDateTime done;
    private String fkName;
    private String info;

    public OperationDto(
            Long id,
            OperationTypeDto type,
            Long fk,
            Long serverId,
            String serverName,
            Long userId,
            String userLogin,
            LocalDateTime done,
            String fkName,
            String info) {
        this.id = id;
        this.type = type;
        this.fk = fk;
        this.serverId = serverId;
        this.serverName = serverName;
        this.userId = userId;
        this.userLogin = userLogin;
        this.done = done;
        this.fkName = fkName;
        this.info = info;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public OperationTypeDto getType() {
        return type;
    }

    public void setType(OperationTypeDto type) {
        this.type = type;
    }

    public Long getFk() {
        return fk;
    }

    public void setFk(Long fk) {
        this.fk = fk;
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

    public LocalDateTime getDone() {
        return done;
    }

    public void setDone(LocalDateTime done) {
        this.done = done;
    }

    public String getFkName() {
        return fkName;
    }

    public void setFkName(String fkName) {
        this.fkName = fkName;
    }

    public String getInfo() {
        return info;
    }

    public void setInfo(String info) {
        this.info = info;
    }
}
