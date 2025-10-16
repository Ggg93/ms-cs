package ru.gl.ms_cs.dto.auth;

public class LoginResponseDto {

    private final String sessionId;

    public LoginResponseDto(String sessionId) {
        this.sessionId = sessionId;
    }

    public String getSessionId() {
        return sessionId;
    }
}
