package ru.gl.ms_cs.dto.auth;

public class LoginResponseDto {

    private final String sessionId;
    private final Long userId;

    public LoginResponseDto(String sessionId, Long userId) {
        this.sessionId = sessionId;
        this.userId = userId;
    }

    public String getSessionId() {
        return sessionId;
    }

    public Long getUserId() {
        return userId;
    }
}
