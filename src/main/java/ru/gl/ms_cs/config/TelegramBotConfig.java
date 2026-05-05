package ru.gl.ms_cs.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.telegram.telegrambots.meta.TelegramBotsApi;
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession;
import ru.gl.ms_cs.enums.ConfigType;
import ru.gl.ms_cs.notification.TelegramBot;
import ru.gl.ms_cs.service.ConfigService;

@Configuration
public class TelegramBotConfig {

    private static final Logger log = LoggerFactory.getLogger(TelegramBotConfig.class);
    private final ConfigService configService;

    public TelegramBotConfig(ConfigService configService) {
        this.configService = configService;
    }

    @Bean
    public TelegramBotsApi telegramBotsApi(TelegramBot telegramBot, ConfigService configService) throws Exception {

        if (!configService.getBooleanValue(ConfigType.TELEGRAM_ENABLED.getKey())) {
            log.info("Telegram-бот отключен в настройках");
            return null;
        }

        TelegramBotsApi api = new TelegramBotsApi(DefaultBotSession.class);
        api.registerBot(telegramBot);
        log.info("Telegram-бот успешно запущен");
        return api;
    }
}
