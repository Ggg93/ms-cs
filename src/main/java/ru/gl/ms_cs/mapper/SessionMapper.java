package ru.gl.ms_cs.mapper;

import org.springframework.stereotype.Component;
import ru.gl.ms_cs.dto.session.SessionDto;
import ru.gl.ms_cs.entity.Session;

@Component
public class SessionMapper {

    public SessionDto toDto(Session session) {
        return new SessionDto(session.getId(),
                session.getUuid(),
                session.getExpiredAt(),
                session.getOpenedAt(),
                session.getUser().getId(),
                session.getUser().getLogin());
    }
}
