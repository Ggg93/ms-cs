package ru.gl.ms_cs.service;

import ru.gl.ms_cs.dto.admin.AgentState;

import java.util.List;

public interface AdminService {

    List<AgentState> getStateOfAgents();
}
