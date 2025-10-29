package ru.gl.ms_cs.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.gl.ms_cs.dto.session.SessionDto;
import ru.gl.ms_cs.mapper.SessionMapper;
import ru.gl.ms_cs.repository.SessionRep;
import ru.gl.ms_cs.service.SecurityService;
import ru.gl.ms_cs.service.SessionService;

import java.util.List;

@Service
public class SessionServiceImpl implements SessionService {

    private final SessionRep sessionRep;
    private final SecurityService securityService;
    private final SessionMapper sessionMapper;

    @Autowired
    public SessionServiceImpl(SessionRep sessionRep, SecurityService securityService, SessionMapper sessionMapper) {
        this.sessionRep = sessionRep;
        this.securityService = securityService;
        this.sessionMapper = sessionMapper;
    }

    @Override
    public List<SessionDto> getSessions() {
        securityService.ensureAdmin();

        return sessionRep.findAll().stream()
                .map(sessionMapper::toDto)
                .toList();
    }
}
