package ru.gl.ms_cs.enums;

public enum ConfigType {
    SESSION_LIFE_MINUTES("session.life.minutes", "60", "Продолжительность жизни сессии"),
    TELEGRAM_BOT_TOKEN("telegram.bot.token", "", "Токен Telegram-бота");

    private final String key;
    private final String defaultValue;
    private final String description;

    ConfigType(String key, String defaultValue, String description) {
        this.key = key;
        this.defaultValue = defaultValue;
        this.description = description;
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
}
