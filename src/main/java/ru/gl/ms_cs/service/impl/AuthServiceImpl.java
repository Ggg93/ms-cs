package ru.gl.ms_cs.service.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.gl.ms_cs.dto.auth.LoginRequestDto;
import ru.gl.ms_cs.dto.auth.LoginResponseDto;
import ru.gl.ms_cs.entity.Session;
import ru.gl.ms_cs.entity.User;
import ru.gl.ms_cs.enums.ConfigType;
import ru.gl.ms_cs.repository.SessionRep;
import ru.gl.ms_cs.repository.UserRep;
import ru.gl.ms_cs.service.AuthService;
import ru.gl.ms_cs.service.ConfigService;
import ru.gl.ms_cs.util.PasswordUtil;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Service
public class AuthServiceImpl implements AuthService {

    private static final Logger log = LoggerFactory.getLogger(AuthServiceImpl.class);
    private final UserRep userRep;
    private final SessionRep sessionRep;
    private final ConfigService configService;
    private final ServerLogServiceImpl serverLogService;

    @Autowired
    public AuthServiceImpl(UserRep userRep,
                           SessionRep sessionRep,
                           ConfigService configService,
                           ServerLogServiceImpl serverLogService) {
        this.userRep = userRep;
        this.sessionRep = sessionRep;
        this.configService = configService;
        this.serverLogService = serverLogService;
    }

    @Transactional
    @Override
    public LoginResponseDto login(LoginRequestDto request) {
        Optional<User> userOpt = userRep.findByLogin(request.getLogin());
        if (userOpt.isEmpty()) throw new RuntimeException("Пользователь не найден");

        User user = userOpt.get();
        if (!PasswordUtil.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Неверные логин или пароль");
        }

        Session session = new Session();
        session.setUuid(UUID.randomUUID().toString());
        session.setUser(user);

        LocalDateTime currentTime = LocalDateTime.now();
        Integer sessionDurationInMinutes = configService.getIntValue(ConfigType.SESSION_LIFE_MINUTES.getKey());

        session.setOpenedAt(currentTime);
        session.setExpiredAt(currentTime.plusMinutes(sessionDurationInMinutes));

        sessionRep.save(session);
        serverLogService.logCreation(session);
        log.info("Пользователь {} N{} успешно авторизован", user.getLogin(), user.getId());
        return new LoginResponseDto(session.getUuid(), user.getId(), null);
    }

    @Transactional
    @Override
    public boolean checkSession(String sessionId) {
        return sessionRep.findByUuid(sessionId)
                .filter(s -> s.getExpiredAt().isAfter(LocalDateTime.now()))
                .isPresent();
    }
}
