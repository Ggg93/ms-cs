package ru.gl.ms_cs.service.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.gl.ms_cs.dto.user.UserToEventConfigDto;
import ru.gl.ms_cs.dto.user.UserToEventConfigFlagsBoxDto;
import ru.gl.ms_cs.entity.Event;
import ru.gl.ms_cs.entity.EventConfig;
import ru.gl.ms_cs.entity.User;
import ru.gl.ms_cs.entity.UserToEventConfig;
import ru.gl.ms_cs.enums.CommunicationChannelType;
import ru.gl.ms_cs.enums.EventType;
import ru.gl.ms_cs.exception.BadRequestException;
import ru.gl.ms_cs.exception.RecordNotFoundException;
import ru.gl.ms_cs.mapper.EventConfigMapper;
import ru.gl.ms_cs.mapper.UserMapper;
import ru.gl.ms_cs.mapper.UserToEventConfigMapper;
import ru.gl.ms_cs.repository.EventConfigRep;
import ru.gl.ms_cs.repository.EventRep;
import ru.gl.ms_cs.repository.UserRep;
import ru.gl.ms_cs.repository.UserToEventConfigRep;
import ru.gl.ms_cs.service.SecurityService;
import ru.gl.ms_cs.service.ServerLogService;
import ru.gl.ms_cs.service.UserToEventConfigService;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class UserToEventConfigServiceImpl implements UserToEventConfigService {

    private static final Logger log = LoggerFactory.getLogger(UserToEventConfigServiceImpl.class);
    private final UserToEventConfigRep rep;
    private final UserToEventConfigMapper mapper;
    private final SecurityService securityService;
    private final ServerLogService serverLogService;
    private final UserRep userRep;
    private final EventRep eventRep;
    private final EventConfigRep eventConfigRep;
    private final UserMapper userMapper;
    private final EventConfigMapper eventConfigMapper;

    public UserToEventConfigServiceImpl(
            UserToEventConfigRep rep,
            UserToEventConfigMapper mapper,
            SecurityService securityService,
            ServerLogService serverLogService,
            UserRep userRep,
            EventRep eventRep,
            EventConfigRep eventConfigRep,
            UserMapper userMapper,
            EventConfigMapper eventConfigMapper) {
        this.rep = rep;
        this.mapper = mapper;
        this.securityService = securityService;
        this.serverLogService = serverLogService;
        this.userRep = userRep;
        this.eventRep = eventRep;
        this.eventConfigRep = eventConfigRep;
        this.userMapper = userMapper;
        this.eventConfigMapper = eventConfigMapper;
    }

    @Override
    public List<UserToEventConfigDto> getAll() {
        return rep.findAll().stream()
                .sorted(Comparator.comparing(UserToEventConfig::getId))
                .map(mapper::toDto)
                .toList();
    }

    @Override
    public void updateFlags(List<UserToEventConfigFlagsBoxDto> flagsBoxes) {

        securityService.ensureAdmin();

        if (flagsBoxes.isEmpty()) {
            throw new BadRequestException("Данные отсутствуют");
        }

        for (UserToEventConfigFlagsBoxDto flagsBox : flagsBoxes) {
            if (!validateInput(flagsBox)) {
                throw new BadRequestException("Привязка оформлена некорректно");
            }
        }

        Long userId = flagsBoxes.get(0).getUserId();

        for (UserToEventConfigFlagsBoxDto flagsBox : flagsBoxes) {

            Long eventConfigId = flagsBox.getEventConfigId();

            UserToEventConfig entity = rep
                    .findByUser_IdAndEventConfig_Id(userId, eventConfigId)
                    .orElseGet(() -> {

                        User user = userRep.findById(userId)
                                .orElseThrow(() -> new RecordNotFoundException("Пользователь не найден"));

                        EventConfig cfg = eventConfigRep.findById(eventConfigId)
                                .orElseThrow(() -> new RecordNotFoundException("Настройка не найдена"));

                        UserToEventConfig bind = new UserToEventConfig();
                        bind.setUser(user);
                        bind.setEventConfig(cfg);
                        return bind;

                    });

            boolean alreadyExists = entity.getId() != null;

            UserToEventConfig entityBeforeChanges = null;
            if (alreadyExists) entityBeforeChanges = new UserToEventConfig(entity);

            entity.setPushAllowed(flagsBox.getPushAllowed());
            entity.setTelegramAllowed(flagsBox.getTelegramAllowed());
            entity.setEmailAllowed(flagsBox.getEmailAllowed());

            rep.save(entity);
            if (alreadyExists) {
                serverLogService.logUpdate(entityBeforeChanges, entity);
            } else {
                serverLogService.logCreation(entity);
            }
        }

        log.info("Привязки пользователя N{} обновлены", userId);
    }

    @Override
    public List<UserToEventConfigDto> getByUser(Long userId) {
        User user = userRep.findById(userId)
                .orElseThrow(() -> new RecordNotFoundException("Пользователь не найден"));

        List<EventConfig> configs = eventConfigRep.findAll();
        List<UserToEventConfig> bindings = rep.findAllByUser_Id(userId);

        // соберем список из реальных значений или пустышек
        List<UserToEventConfigDto> res = configs.stream()
                .map(cfg -> {
                    UserToEventConfig bind = bindings.stream()
                            .filter(b -> b.getEventConfig().getId().equals(cfg.getId()))
                            .findFirst()
                            .orElse(null);

                    return new UserToEventConfigDto(
                            bind != null ? bind.getId() : null,
                            userMapper.toDto(user, false),
                            eventConfigMapper.toDto(cfg),
                            bind != null ? bind.getPushAllowed() : false,
                            bind != null ? bind.getTelegramAllowed() : false,
                            bind != null ? bind.getEmailAllowed() : false);
                }).toList();
        return res;
    }

    @Override
    public void cancelCommuncationChannel(Long userId, CommunicationChannelType communicationChannelType) {

        List<UserToEventConfig> bindings = rep.findAllByUser_Id(userId);
        Map<Long, UserToEventConfig> bindingsBeforeChanges = bindings.stream()
                .map(UserToEventConfig::new)
                .collect(Collectors.toMap(UserToEventConfig::getId, b -> b));
        log.info("найдено {} привязок пользователя N{}", bindings.size(), userId);
        if (bindings.isEmpty()) return;

        bindings.forEach(b -> {
            switch (communicationChannelType) {
                case PUSH -> b.setPushAllowed(false);
                case TELEGRAM -> b.setTelegramAllowed(false);
                case EMAIL -> b.setEmailAllowed(false);
            }
        });

        rep.saveAll(bindings);
        for (UserToEventConfig binding : bindings) {
            serverLogService.logUpdate(bindingsBeforeChanges.get(binding.getId()), binding);
        }
        log.info("Канал {} для пользователя N{} отменен, все привязки по этому каналу удалены",
                communicationChannelType,
                userId);
    }

    @Override
    public List<User> findRecipientsByEventConfigId(Long eventId) {

        Event event = eventRep.findById(eventId)
                .orElseThrow(() -> new RecordNotFoundException("Событие не найдено"));
        EventType eventType = event.getType();
        EventConfig eventConfig = eventConfigRep.findByType(eventType).orElseThrow(() -> new RecordNotFoundException("Тип события не найден"));

        List<User> users = new ArrayList<>();

        List<UserToEventConfig> activeBindings = rep.findActiveBindingsByEventConfigId(eventConfig.getId());
        if (activeBindings.isEmpty()) return users;

        Set<Long> ids = activeBindings.stream()
                .map(b -> b.getUser().getId())
                .collect(Collectors.toSet());

        users.addAll(userRep.findAllByIdIn(ids));
        return users;
    }

    @Transactional
    @Override
    public Set<CommunicationChannelType> getAllowedByUserChannelsByEvent(Long eventId, Long userId) {
        Event event = eventRep.findById(eventId)
                .orElseThrow(() -> new RecordNotFoundException("Событие не найдено"));
        EventType eventType = event.getType();
        EventConfig eventConfig = eventConfigRep.findByType(eventType).orElseThrow(() -> new RecordNotFoundException("Тип события не найден"));

        UserToEventConfig rules = rep
                .findByUser_IdAndEventConfig_Id(userId, eventConfig.getId())
                .orElseThrow(() -> new RecordNotFoundException("Привязки не найдены"));

        Set<CommunicationChannelType> allowedChannels = new HashSet<>();
        if (rules.getEmailAllowed()) {
            allowedChannels.add(CommunicationChannelType.EMAIL);
        }
        if (rules.getPushAllowed()) {
            allowedChannels.add(CommunicationChannelType.PUSH);
        }
        if (rules.getTelegramAllowed()) {
            allowedChannels.add(CommunicationChannelType.TELEGRAM);
        }

        return allowedChannels;
    }

    private boolean validateInput(UserToEventConfigFlagsBoxDto flagsBox) {
        return flagsBox.getUserId() != null
                && flagsBox.getPushAllowed() != null
                && flagsBox.getTelegramAllowed() != null
                && flagsBox.getEmailAllowed() != null;
    }
}
