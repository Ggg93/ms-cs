package ru.gl.ms_cs.dto.session;

import java.time.LocalDateTime;

public class SessionDto {

    private Long id;
    private String uuid;
    private LocalDateTime expiredAt;
    private LocalDateTime openedAt;
    private Long userId;
    private String userLogin;
    private Long serverId;
    private String serverName;

    public SessionDto(
            Long id,
            String uuid,
            LocalDateTime expiredAt,
            LocalDateTime openedAt,
            Long userId,
            String userLogin,
            Long serverId,
            String serverName) {
        this.id = id;
        this.uuid = uuid;
        this.expiredAt = expiredAt;
        this.openedAt = openedAt;
        this.userId = userId;
        this.userLogin = userLogin;
        this.serverId = serverId;
        this.serverName = serverName;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public LocalDateTime getExpiredAt() {
        return expiredAt;
    }

    public void setExpiredAt(LocalDateTime expiredAt) {
        this.expiredAt = expiredAt;
    }

    public LocalDateTime getOpenedAt() {
        return openedAt;
    }

    public void setOpenedAt(LocalDateTime openedAt) {
        this.openedAt = openedAt;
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
}
