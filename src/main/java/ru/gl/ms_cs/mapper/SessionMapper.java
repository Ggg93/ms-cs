package ru.gl.ms_cs.mapper;

import org.springframework.stereotype.Component;
import ru.gl.ms_cs.dto.session.SessionDto;
import ru.gl.ms_cs.entity.Server;
import ru.gl.ms_cs.entity.Session;
import ru.gl.ms_cs.entity.User;

@Component
public class SessionMapper {

    public SessionDto toDto(Session session) {
        User user = session.getUser();
        Server server = session.getServer();
        return new SessionDto(session.getId(),
                session.getUuid(),
                session.getExpiredAt(),
                session.getOpenedAt(),
                user != null ? session.getUser().getId() : null,
                user != null ? session.getUser().getLogin() : null,
                server != null ? session.getServer().getId() : null,
                server != null ? session.getServer().getName() : null);
    }
}
