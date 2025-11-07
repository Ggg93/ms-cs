package ru.gl.ms_cs.dto.agent;

public class AgentStatusResponseDto {
    private String status;
    private String error;

    public AgentStatusResponseDto(String status, String error) {
        this.status = status;
        this.error = error;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }
}
