package ru.gl.ms_cs.dto.auth;

public class LoginResponseDto {

    private final String sessionId;
    private final Long userId;
    private final Long serverId;

    public LoginResponseDto(String sessionId, Long userId, Long serverId) {
        this.sessionId = sessionId;
        this.userId = userId;
        this.serverId = serverId;
    }

    public String getSessionId() {
        return sessionId;
    }

    public Long getUserId() {
        return userId;
    }

    public Long getServerId() {
        return serverId;
    }
}
