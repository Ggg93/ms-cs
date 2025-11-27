package ru.gl.ms_cs.service;

import jakarta.servlet.http.HttpServletRequest;
import ru.gl.ms_cs.dto.agent.AgentGetConfigurationResponseDto;
import ru.gl.ms_cs.dto.agent.AgentStatusResponseDto;
import ru.gl.ms_cs.dto.auth.LoginResponseDto;
import ru.gl.ms_cs.dto.event.EventDto;
import ru.gl.ms_cs.dto.task.TaskDto;

import java.io.IOException;
import java.io.InputStream;

public interface AgentService {

    boolean checkConnection();

    LoginResponseDto auth(HttpServletRequest request);

    AgentStatusResponseDto receiveEventFromAgent(EventDto event);

    AgentGetConfigurationResponseDto getConfiguration(Long serverId);

    AgentStatusResponseDto updateTaskStatus(TaskDto taskDto);

    void saveTaskLogs(Long taskId, InputStream is) throws IOException;
}
