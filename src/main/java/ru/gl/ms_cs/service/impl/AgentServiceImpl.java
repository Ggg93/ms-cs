package ru.gl.ms_cs.service.impl;

import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.gl.ms_cs.dto.agent.AgentGetConfigurationResponseDto;
import ru.gl.ms_cs.dto.agent.AgentStatusResponseDto;
import ru.gl.ms_cs.dto.app.AppDto;
import ru.gl.ms_cs.dto.auth.LoginResponseDto;
import ru.gl.ms_cs.dto.event.EventConfigDto;
import ru.gl.ms_cs.dto.event.EventDto;
import ru.gl.ms_cs.entity.*;
import ru.gl.ms_cs.enums.ConfigType;
import ru.gl.ms_cs.exception.BadRequestException;
import ru.gl.ms_cs.exception.RecordNotFoundException;
import ru.gl.ms_cs.mapper.AppMapper;
import ru.gl.ms_cs.mapper.EventConfigMapper;
import ru.gl.ms_cs.mapper.EventMapper;
import ru.gl.ms_cs.repository.*;
import ru.gl.ms_cs.service.AgentService;
import ru.gl.ms_cs.service.ConfigService;
import ru.gl.ms_cs.service.ServerService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class AgentServiceImpl implements AgentService {

    private static final Logger log = LoggerFactory.getLogger(AgentServiceImpl.class);
    private final SessionRep sessionRep;
    private final ConfigService configService;
    private final ServerRep serverRep;
    private final ServerService serverService;
    private final EventRep eventRep;
    private final EventMapper eventMapper;
    private final EventConfigRep eventConfigRep;
    private final EventConfigMapper eventConfigMapper;
    private final ServerLogServiceImpl serverLogService;
    private final AppRep appRep;
    private final AppMapper appMapper;

    public AgentServiceImpl(
            SessionRep sessionRep,
            ConfigService configService,
            ServerRep serverRep,
            ServerService serverService,
            EventRep eventRep,
            EventMapper eventMapper,
            EventConfigRep eventConfigRep,
            EventConfigMapper eventConfigMapper,
            ServerLogServiceImpl serverLogService,
            AppRep appRep,
            AppMapper appMapper) {
        this.sessionRep = sessionRep;
        this.configService = configService;
        this.serverRep = serverRep;
        this.serverService = serverService;
        this.eventRep = eventRep;
        this.eventMapper = eventMapper;
        this.eventConfigRep = eventConfigRep;
        this.eventConfigMapper = eventConfigMapper;
        this.serverLogService = serverLogService;
        this.appRep = appRep;
        this.appMapper = appMapper;
    }

    @Override
    public boolean checkConnection() {
        return true;
    }

    @Transactional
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

    @Transactional(readOnly = true)
    @Override
    public AgentGetConfigurationResponseDto getConfiguration(Long serverId) {

        AgentStatusResponseDto statusResponse = new AgentStatusResponseDto("OK", "");
        AgentGetConfigurationResponseDto response = new AgentGetConfigurationResponseDto(statusResponse);

        // собираем приложения
        List<AppDto> apps = appRep.findAllByServerId(serverId)
                .stream()
                .map(appMapper::toDto)
                .toList();
        response.getApps().addAll(apps);

        // собираем приложения
        List<EventConfigDto> eventConfigs = eventConfigRep.findAll()
                .stream()
                .map(eventConfigMapper::toDto)
                .toList();
        response.getEventConfigs().addAll(eventConfigs);

        log.info("Отправляем данные: apps={}, eventConfigs={}", apps.size(), eventConfigs.size());

        return response;
    }

    @Transactional
    @Override
    public AgentStatusResponseDto receiveEventFromAgent(EventDto eventDto) {
        if (eventDto == null) throw new BadRequestException("Ошибка: отсутствует событие");

        Server server = serverRep
                .findById(eventDto.getServerId())
                .orElseThrow(() -> new RecordNotFoundException("Сервер не найден"));

        Event event = eventMapper.toEntity(eventDto);
        eventRep.save(event);
        serverLogService.logCreation(event);
        log.info("Зарегистрировано событие: сервер={}, тип={}", server.getName(), event.getType());

        // тут нужно сделать алгоритм уведомления

        AgentStatusResponseDto responseDto = new AgentStatusResponseDto("OK", "");
        return responseDto;
    }
}
