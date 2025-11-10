package ru.gl.ms_cs.service;

import org.springframework.data.domain.Page;
import ru.gl.ms_cs.dto.session.SessionDto;
import ru.gl.ms_cs.enums.SessionSortType;

import java.util.List;

public interface SessionService {

    List<SessionDto> getSessions();

    List<SessionSortType> getSortTypes();

    Page<SessionDto> getSessionsPaged(int page, int size, SessionSortType sortType);
}
