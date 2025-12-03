package ru.gl.ms_cs.notification;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardRow;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import ru.gl.ms_cs.dto.admin.AgentState;
import ru.gl.ms_cs.dto.agent.HeartbeatResponse;
import ru.gl.ms_cs.dto.user.UserDto;
import ru.gl.ms_cs.enums.ConfigType;
import ru.gl.ms_cs.service.AdminService;
import ru.gl.ms_cs.service.ConfigService;
import ru.gl.ms_cs.service.UserService;
import ru.gl.ms_cs.util.TelegramUtils;

import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

@Component
public class TelegramBot extends TelegramLongPollingBot {

    private static final Logger log = LoggerFactory.getLogger(TelegramBot.class);
    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("dd LLL yyyy, HH:mm", new Locale("ru"));
    private String botName;
    private String botToken;

    private final UserService userService;
    private final AdminService adminService;
    private final ConfigService configService;

    public TelegramBot(UserService userService, AdminService adminService, ConfigService configService) {
        this.userService = userService;
        this.adminService = adminService;
        this.configService = configService;

        botName = configService.getStringValue(ConfigType.TELEGRAM_BOT_NAME.getKey());
        botToken = configService.getStringValue(ConfigType.TELEGRAM_BOT_TOKEN.getKey());
    }

    @Override
    public String getBotUsername() {
        return botName;
    }

    @Override
    public String getBotToken() {
        return botToken;
    }

    @Override
    public void onUpdateReceived(Update update) {
        if (update.hasMessage() && update.getMessage().hasText()) {
            try {
                String text = update.getMessage().getText().trim();
                Long chatId = update.getMessage().getChatId();
                UserDto user = userService.findByTelegramChatId(chatId);

                // обрабатываем начало диалога (/start)
                if (text.equalsIgnoreCase("/start")) {
                    sendGreeting(chatId);
                    return;
                }

                // авторизация
                if (user == null || !user.getTelegramAuthorized()) {
                    handleAuthorization(chatId, text);
                    return;
                }

                handleAuthorizedCommands(chatId, user, text);
            } catch (Exception e) {
                log.error("Ошибка в обработке входящего обновления", e);
            }
        }
    }

    private void handleAuthorizedCommands(Long chatId, UserDto user, String text) throws TelegramApiException {

        // обрабатываем ошибочную повторную авторизацию
        if (text.equalsIgnoreCase("Вход")) {
            SendMessage message = new SendMessage();
            message.setChatId(chatId);
            message.setText("Вы уже авторизованы. Пожалуйста, выберите доступную команду из списка.");
            message.setReplyMarkup(getMainKeyBoard());

            execute(message);
            return;
        }

        if (text.equalsIgnoreCase("Проверить состояние") || text.equalsIgnoreCase("/status")) {

            List<AgentState> agentStates = adminService.getStateOfAgents();

            StringBuilder sb = new StringBuilder();
            for (AgentState s : agentStates) {

                sb.append("🔹 *Сервер:* ").append(s.getServerName()).append("\n")
                        .append("Клиент: ").append(s.getCustomerName()).append("\n")
                        .append("Активен: ").append(s.isServerActive() ? "Да" : "Нет").append("\n")
                        .append("Подключён: ").append(s.isConnected() ? "Да" : "Нет").append("\n");

                // Версия агента
                if (s.getVersion() != null) {
                    sb.append("Версия агента: ").append(s.getVersion()).append("\n");
                }

                // Heartbeat
                HeartbeatResponse hb = s.getHeartbeatResponse();
                if (hb != null) {
                    sb.append("\n📊 *Статистика работы агента*\n")
                            .append("За контрольное время *").append(hb.getWindowMinutes()).append(" минут* выполнено:\n")
                            .append("• Проверок: ").append(hb.getChecks()).append("\n")
                            .append("• Заданий: ").append(hb.getTasks()).append("\n")
                            .append("• Событий: ").append(hb.getEvents()).append("\n");

                    if (hb.getLastConfigReceived() != null) {
                        sb.append("Последняя конфигурация получена: ")
                                .append(hb.getLastConfigReceived().format(DATE_TIME_FORMATTER)).append("\n");
                    }
                }

                sb.append("\n-------------------------\n\n");
            }

            SendMessage message = new SendMessage();
            message.setChatId(chatId);
            message.setParseMode("Markdown");
            message.setText(sb.length() > 0 ? sb.toString() : "Состояние серверов недоступно.");
            message.setReplyMarkup(getMainKeyBoard());

            execute(message);
        } else {
            SendMessage message = new SendMessage();
            message.setChatId(chatId);
            message.setText("Ошибка: неизвестная команда");
            message.setReplyMarkup(getMainKeyBoard());

            execute(message);
        }
    }

    private void sendGreeting(Long chatId) throws TelegramApiException {
        SendMessage message = new SendMessage();
        message.setChatId(chatId);
        message.setText(TelegramUtils.GREETING_MESSAGE);

        // передаем кнопку "Вход"
        ReplyKeyboardMarkup keyboard = getGreetingKeyBoard();
        message.setReplyMarkup(keyboard);

        execute(message);
    }

    private void handleAuthorization(Long chatId, String text) throws Exception {

        SendMessage message = new SendMessage();
        message.setChatId(chatId);

        if (text.equalsIgnoreCase("Вход")) {
            message.setText(TelegramUtils.AUTH_MESSAGE);

            execute(message);
            return;
        }

        String[] parts = text.split("\\s+");
        if (parts.length != 2) {
            message.setText("Ошибка: не удалось распознать команду");

            execute(message);
        } else {
            String login = parts[0];
            String invitationToken = parts[1];
            boolean authorized = userService.checkInvitationToken(chatId, login, invitationToken);

            if (!authorized) {
                message.setText("Не удалось выполнить авторизацию. Пожалуйста, обратитесь к администратору.");
                message.setReplyMarkup(getGreetingKeyBoard());
            } else {
                UserDto user = userService.findByTelegramChatId(chatId);
                String userName = user.getLongName();

                message.setText("Добро пожаловать, " + userName + "!");
                message.setReplyMarkup(getMainKeyBoard());
            }

            execute(message);
        }
    }

    private ReplyKeyboardMarkup getGreetingKeyBoard() {
        ReplyKeyboardMarkup keyboard = new ReplyKeyboardMarkup();
        KeyboardRow row = new KeyboardRow();
        row.add("Вход");
        keyboard.setKeyboard(Collections.singletonList(row));
        keyboard.setResizeKeyboard(true);
        keyboard.setOneTimeKeyboard(false);

        return keyboard;
    }

    private ReplyKeyboardMarkup getMainKeyBoard() {
        ReplyKeyboardMarkup keyboard = new ReplyKeyboardMarkup();
        KeyboardRow row = new KeyboardRow();
        row.add("Проверить состояние");
        keyboard.setKeyboard(Collections.singletonList(row));
        keyboard.setResizeKeyboard(true);
        keyboard.setOneTimeKeyboard(false);

        return keyboard;
    }
}
