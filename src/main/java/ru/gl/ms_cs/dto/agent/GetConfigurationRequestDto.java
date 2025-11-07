package ru.gl.ms_cs.dto.agent;

public class GetConfigurationRequestDto {

    private Long serverId;

    public GetConfigurationRequestDto(Long serverId) {
        this.serverId = serverId;
    }

    public Long getServerId() {
        return serverId;
    }

    public void setServerId(Long serverId) {
        this.serverId = serverId;
    }
}
