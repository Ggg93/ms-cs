package ru.gl.ms_cs.notification;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import ru.gl.ms_cs.dto.event.EventDto;
import ru.gl.ms_cs.dto.user.UserDto;
import ru.gl.ms_cs.enums.CommunicationChannelType;

import java.time.format.DateTimeFormatter;
import java.util.Locale;

@Component
public class TelegramSender implements ChannelSender {

    private static final Logger log = LoggerFactory.getLogger(TelegramSender.class);
    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("dd LLL yyyy, HH:mm", new Locale("ru"));
    private final TelegramBot telegramBot;

    public TelegramSender(TelegramBot telegramBot) {
        this.telegramBot = telegramBot;
    }

    @Override
    public CommunicationChannelType getType() {
        return CommunicationChannelType.TELEGRAM;
    }

    @Override
    public boolean send(EventDto event, UserDto user) {
        if (!user.getTelegramAuthorized() || !user.isTelegramAllowed()) return false;

        SendMessage message = new SendMessage();
        message.setChatId(user.getTelegramChatId());
        message.setText(createEventMessage(event));

        try {
            telegramBot.execute(message);
            log.info("Уведомление о событии N{} успешно отправлено пользователю N{} в Telegram", event.getId(), user.getId());
            return true;

        } catch (TelegramApiException e) {
            log.error("Произошла ошибка при попытке отправки telegram-уведомления", e);
            return false;
        }
    }

    private String createEventMessage(EventDto event) {
        String createdFormatted = event.getCreated() != null
                ? event.getCreated().format(DATE_TIME_FORMATTER)
                : "—";

        StringBuilder sb = new StringBuilder();
        sb.append("🔔 Событие #").append(event.getId()).append("\n\n")
                .append("Тип: ")
                .append(event.getType() != null ? event.getType().getDescription() : "—")
                .append("\n")
                .append("Сервер: ")
                .append(event.getServerName() != null ? event.getServerName() : "—")
                .append("\n")
                .append("Создано: ")
                .append(createdFormatted)
                .append("\n")
                .append("Приложение: ")
                .append(event.getAppName() != null ? event.getAppName() : "—")
                .append("\n")
                .append("Описание: ")
                .append(event.getNote() != null ? event.getNote() : "—");

        return sb.toString();
    }
}
