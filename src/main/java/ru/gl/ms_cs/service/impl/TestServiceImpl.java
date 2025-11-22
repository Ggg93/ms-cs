package ru.gl.ms_cs.service.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import ru.gl.ms_cs.entity.App;
import ru.gl.ms_cs.enums.ConfigType;
import ru.gl.ms_cs.exception.RecordNotFoundException;
import ru.gl.ms_cs.exception.TestModeException;
import ru.gl.ms_cs.repository.AppRep;
import ru.gl.ms_cs.repository.SessionRep;
import ru.gl.ms_cs.service.ConfigService;
import ru.gl.ms_cs.service.TestService;
import ru.gl.ms_cs.util.StringUtils;

import javax.security.sasl.AuthenticationException;


@Service
public class TestServiceImpl implements TestService {

    private static final Logger log = LoggerFactory.getLogger(TestServiceImpl.class);
    private final SessionRep sessionRep;
    private final AppRep appRep;
    private final ConfigService configService;

    public TestServiceImpl(SessionRep sessionRep, AppRep appRep, ConfigService configService) {
        this.sessionRep = sessionRep;
        this.appRep = appRep;
        this.configService = configService;
    }

    @Override
    public boolean testConnection(String authHeader) throws AuthenticationException {

        App app = appRep.findByHostContainingOrHostContaining("localhost", "127.0.0.1")
                .orElseThrow(() -> new RecordNotFoundException("Приложение не найдено"));

        String token = app.getApiToken();
        if (StringUtils.isNullOrEmpty(token)) {
            log.info("Ошибка: не задан токен SELF-приложения!");
            throw new IllegalStateException("Токен приложения отсутствует");
        }

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            log.info("Ошибка: не пришел токен от агента!");
            throw new AuthenticationException("Ошибка формата токена");
        }

        String providedToken = authHeader.substring("Bearer ".length()).trim();
        if (!token.equals(providedToken)) {
            log.info("Ошибка: агент прислал некорректный токен");
            throw new AuthenticationException("Ошибка авторизации");
        }

        // имитируем отказ контролируемого приложения для агента
        if (configService.getBooleanValue(ConfigType.CS_TEST_MODE.getKey())) {
            throw new TestModeException("Ошибка: ЦС работает в режиме тестирования");
        }

        log.info("Итого работы custom-чекпоинта: OK");
        return true;
    }

    @Override
    public boolean health(String authHeader) throws AuthenticationException {
        App app = appRep.findByHostContainingOrHostContaining("localhost", "127.0.0.1")
                .orElseThrow(() -> new RecordNotFoundException("Приложение не найдено"));

        String token = app.getApiToken();
        if (StringUtils.isNullOrEmpty(token)) {
            log.info("Ошибка: не задан токен SELF-приложения!");
            throw new IllegalStateException("Токен приложения отсутствует");
        }

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            log.info("Ошибка: не пришел токен от агента!");
            throw new AuthenticationException("Ошибка формата токена");
        }

        String providedToken = authHeader.substring("Bearer ".length()).trim();
        if (!token.equals(providedToken)) {
            log.info("Ошибка: агент прислал некорректный токен");
            throw new AuthenticationException("Ошибка авторизации");
        }

        // имитируем отказ контролируемого приложения для агента
        if (configService.getBooleanValue(ConfigType.CS_TEST_MODE.getKey())) {
            throw new TestModeException("Ошибка: ЦС работает в режиме тестирования");
        }

        Long sessions = sessionRep.count();
        log.info("Итого работы health-чекпоинта: {}", sessions != null);
        return sessions != null;
    }


}
