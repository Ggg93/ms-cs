package ru.gl.ms_cs.dto.user;

public class RegisterPushTokenRequest {

    private Long userId;
    private String fcmToken;

    public RegisterPushTokenRequest() {
    }

    public RegisterPushTokenRequest(Long userId, String fcmToken) {
        this.userId = userId;
        this.fcmToken = fcmToken;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getFcmToken() {
        return fcmToken;
    }

    public void setFcmToken(String fcmToken) {
        this.fcmToken = fcmToken;
    }
}
