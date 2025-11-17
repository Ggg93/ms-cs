package ru.gl.ms_cs.dto.agent;

import ru.gl.ms_cs.dto.app.AppDto;
import ru.gl.ms_cs.dto.event.EventConfigDto;

import java.util.ArrayList;
import java.util.List;

public class AgentGetConfigurationResponseDto {

    private AgentStatusResponseDto agentStatusResponseDto;
    private List<AppDto> apps = new ArrayList<>();
    private List<EventConfigDto> eventConfigs = new ArrayList<>();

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

    public List<EventConfigDto> getEventConfigs() {
        return eventConfigs;
    }

    public void setEventConfigs(List<EventConfigDto> eventConfigs) {
        this.eventConfigs = eventConfigs;
    }
}
