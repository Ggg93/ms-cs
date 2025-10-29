package ru.gl.ms_cs.service;

import ru.gl.ms_cs.dto.session.SessionDto;

import java.util.List;

public interface SessionService {

    List<SessionDto> getSessions();
}
