package ru.gl.ms_cs.service.impl;

import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import ru.gl.ms_cs.dto.agent.AgentEventResponseDto;
import ru.gl.ms_cs.dto.auth.LoginResponseDto;
import ru.gl.ms_cs.dto.event.EventDto;
import ru.gl.ms_cs.entity.Event;
import ru.gl.ms_cs.entity.Server;
import ru.gl.ms_cs.entity.Session;
import ru.gl.ms_cs.enums.ConfigType;
import ru.gl.ms_cs.exception.BadRequestException;
import ru.gl.ms_cs.mapper.EventMapper;
import ru.gl.ms_cs.repository.EventRep;
import ru.gl.ms_cs.repository.SessionRep;
import ru.gl.ms_cs.service.AgentService;
import ru.gl.ms_cs.service.ConfigService;
import ru.gl.ms_cs.service.ServerService;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class AgentServiceImpl implements AgentService {

    private static final Logger log = LoggerFactory.getLogger(AgentServiceImpl.class);
    private final SessionRep sessionRep;
    private final ConfigService configService;
    private final ServerService serverService;
    private final EventRep eventRep;
    private final EventMapper eventMapper;
    private final ServerLogServiceImpl serverLogService;

    public AgentServiceImpl(
            SessionRep sessionRep,
            ConfigService configService,
            ServerService serverService,
            EventRep eventRep,
            EventMapper eventMapper,
            ServerLogServiceImpl serverLogService) {
        this.sessionRep = sessionRep;
        this.configService = configService;
        this.serverService = serverService;
        this.eventRep = eventRep;
        this.eventMapper = eventMapper;
        this.serverLogService = serverLogService;
    }

    @Override
    public boolean checkConnection() {
        return true;
    }

    @Override
    public LoginResponseDto auth(HttpServletRequest request) {

        Server server = serverService.getServerByRequest(request);
        Session session = new Session();
        session.setUuid(UUID.randomUUID().toString());
        session.setServer(server);

        LocalDateTime currentTime = LocalDateTime.now();
        Integer sessionDurationInMinutes = configService.getIntValue(ConfigType.SESSION_LIFE_MINUTES.getKey());

        session.setOpenedAt(currentTime);
        session.setExpiredAt(currentTime.plusMinutes(sessionDurationInMinutes));

        sessionRep.save(session);
        serverLogService.logCreation(session);
        log.info("Сервер {} открыл сессию {}", server.getName(), session.getUuid());

        return new LoginResponseDto(session.getUuid(), null, server.getId());
    }

    @Override
    public AgentEventResponseDto receiveEventFromAgent(HttpServletRequest request, EventDto eventDto) {
        if (eventDto == null) throw new BadRequestException("Ошибка: отсутствует событие");

        Server server = serverService.getServerByRequest(request);
        eventDto.setServerId(server.getId());

        Event event = eventMapper.toEntity(eventDto);
        eventRep.save(event);
        serverLogService.logCreation(event);
        log.info("Зарегистрировано событие: сервер={}, тип={}", server.getName(), event.getType());

        // тут нужно сделать алгоритм уведомления

        AgentEventResponseDto responseDto = new AgentEventResponseDto("OK", "");
        return responseDto;
    }
}
