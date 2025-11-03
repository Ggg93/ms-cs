package ru.gl.ms_cs.enums;

public enum ConfigType {
    SESSION_LIFE_MINUTES("session.life.minutes", "60", "Продолжительность жизни сессии", false),
    TELEGRAM_BOT_TOKEN("telegram.bot.token", "", "Токен Telegram-бота", true),
    REPORTS_STORAGE_DIRECTORY("reports.directory", "", "Директория хранения отчетов", false),
    MAIL_SMTP_HOST("mail.smtp.host", "", "SMTP-сервер", false),
    MAIL_SMTP_PORT("mail.smtp.port", "", "Порт SMTP", false),
    MAIL_SMTP_LOGIN("mail.smtp.login", "", "Логин SMTP", false),
    MAIL_SMTP_PASS("mail.smtp.pass", "", "Пароль SMTP", true),
    MAIL_SMTP_SSL("mail.smtp.ssl", "", "Использовать SSL/TLS при подключении к SMTP", false),
    MAIL_SENDER_ADDRESS("mail.sender.address", "", "Адрес отправителя", false);

    private final String key;
    private final String defaultValue;
    private final String description;
    private final boolean hidden;

    ConfigType(String key, String defaultValue, String description, boolean hidden) {
        this.key = key;
        this.defaultValue = defaultValue;
        this.description = description;
        this.hidden = hidden;
    }

    public String getKey() {
        return key;
    }

    public String getDefaultValue() {
        return defaultValue;
    }

    public String getDescription() {
        return description;
    }

    public boolean isHidden() {
        return hidden;
    }
}
