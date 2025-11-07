package ru.gl.ms_cs.dto.agent;

import ru.gl.ms_cs.dto.app.AppDto;

import java.util.ArrayList;
import java.util.List;

public class AgentGetConfigurationResponseDto {

    private AgentStatusResponseDto agentStatusResponseDto;
    private List<AppDto> apps = new ArrayList<>();

    public AgentGetConfigurationResponseDto(AgentStatusResponseDto agentStatusResponseDto) {
        this.agentStatusResponseDto = agentStatusResponseDto;
    }

    public AgentStatusResponseDto getAgentStatusResponseDto() {
        return agentStatusResponseDto;
    }

    public void setAgentStatusResponseDto(AgentStatusResponseDto agentStatusResponseDto) {
        this.agentStatusResponseDto = agentStatusResponseDto;
    }

    public List<AppDto> getApps() {
        return apps;
    }

    public void setApps(List<AppDto> apps) {
        this.apps = apps;
    }
}
