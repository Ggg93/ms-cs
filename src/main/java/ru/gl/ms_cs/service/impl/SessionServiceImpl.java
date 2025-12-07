package ru.gl.ms_cs.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.gl.ms_cs.dto.session.SessionDto;
import ru.gl.ms_cs.entity.Session;
import ru.gl.ms_cs.enums.SessionSortType;
import ru.gl.ms_cs.mapper.SessionMapper;
import ru.gl.ms_cs.repository.SessionRep;
import ru.gl.ms_cs.service.SecurityService;
import ru.gl.ms_cs.service.SessionService;

import java.util.Arrays;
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

    @Transactional(readOnly = true)
    @Override
    public List<SessionDto> getSessions() {
        securityService.ensureAdmin();

        return sessionRep.findAll().stream()
                .map(sessionMapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    @Override
    public List<SessionSortType> getSortTypes() {
        return Arrays.stream(SessionSortType.values()).toList();
    }

    @Transactional(readOnly = true)
    @Override
    public Page<SessionDto> getSessionsPaged(int page, int size, SessionSortType sortType) {
        securityService.ensureSupport();

        Sort sort = switch (sortType) {
            case ID_ASC -> Sort.by("id").ascending();
            case ID_DESC -> Sort.by("id").descending();
        };

        PageRequest pageRequest = PageRequest.of(page, size, sort);
        Page<Session> responsePage = sessionRep.findAll(pageRequest);
        return responsePage.map(sessionMapper::toDto);
    }
}
