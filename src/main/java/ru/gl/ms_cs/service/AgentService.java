package ru.gl.ms_cs.service;

import jakarta.servlet.http.HttpServletRequest;
import ru.gl.ms_cs.dto.agent.AgentEventResponseDto;
import ru.gl.ms_cs.dto.auth.LoginResponseDto;
import ru.gl.ms_cs.dto.event.EventDto;

public interface AgentService {

    boolean checkConnection();

    LoginResponseDto auth(HttpServletRequest request);

    AgentEventResponseDto receiveEventFromAgent(HttpServletRequest request, EventDto event);
}
