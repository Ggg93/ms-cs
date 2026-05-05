package ru.gl.ms_cs.enums;

public enum ConfigType {
    SESSION_LIFE_MINUTES("session.life.minutes", "60", "Продолжительность жизни сессии", false, ConfigValueType.INTEGER),
    TELEGRAM_BOT_TOKEN("telegram.bot.token", "", "Токен Telegram-бота", true, ConfigValueType.STRING),
    REPORTS_STORAGE_DIRECTORY("reports.directory", "", "Директория хранения отчетов", false, ConfigValueType.STRING),
    TASKS_STORAGE_DIRECTORY("tasks.directory", "", "Директория хранения задач", false, ConfigValueType.STRING),
    MAIL_SMTP_HOST("mail.smtp.host", "", "SMTP-сервер", false, ConfigValueType.STRING),
    MAIL_SMTP_PORT("mail.smtp.port", "", "Порт SMTP", false, ConfigValueType.INTEGER),
    MAIL_SMTP_LOGIN("mail.smtp.login", "", "Логин SMTP", false, ConfigValueType.STRING),
    MAIL_SMTP_PASS("mail.smtp.pass", "", "Пароль SMTP", true, ConfigValueType.STRING),
    MAIL_SMTP_SSL("mail.smtp.ssl", "", "Использовать SSL/TLS при подключении к SMTP", false, ConfigValueType.BOOLEAN),
    MAIL_SENDER_ADDRESS("mail.sender.address", "", "Адрес отправителя", false, ConfigValueType.STRING),
    CS_TEST_MODE("cs.test.mode", "false", "Работа ЦС в режиме \"Тест\"", false, ConfigValueType.BOOLEAN),
    NOTIFICATION_DELIVERY_ATTEMPTS_LIMIT("notification.limit", "10", "Лимит попыток отправок уведомлений", false, ConfigValueType.INTEGER),
    TELEGRAM_BOT_NAME("telegram.bot.name", "", "Имя Telegram-бота", false, ConfigValueType.STRING),
    JPA_LOGS_ENABLED("app.jpa.logs", "true", "Сохранять JPA-логи", false, ConfigValueType.BOOLEAN),
    ACTUATOR_ENABLED("app.actuator", "false", "Разрешить доступ к актуатору", false, ConfigValueType.BOOLEAN),
    TELEGRAM_ENABLED("telegram.bot.enabled", "false", "Использовать Telegram-бот", false, ConfigValueType.BOOLEAN);

    private final String key;
    private final String defaultValue;
    private final String description;
    private final boolean hidden;
    private final ConfigValueType valueType;

    ConfigType(String key, String defaultValue, String description, boolean hidden, ConfigValueType valueType) {
        this.key = key;
        this.defaultValue = defaultValue;
        this.description = description;
        this.hidden = hidden;
        this.valueType = valueType;
    }

    public static ConfigType getValueByKey(String key) {
        for (ConfigType config : values()) {
            if (config.getKey().equals(key)) return config;
        }
        return null;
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

    public ConfigValueType getValueType() {
        return valueType;
    }
}
