package ru.gl.ms_cs.enums;

public enum ActionType {
    CONNECTION_CHECK("Проверка соединения (ping)"),
    ENDPOINT_CHECK("Проверка ответа эндпоинта (=200)"),
    DB_HEALTH_CHECK("Проверка БД на отсутствие блокировок");

    private final String description;

    ActionType(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
