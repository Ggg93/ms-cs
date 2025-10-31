package ru.gl.ms_cs.enums;

public enum TaskType {
    REBOOT_APP("Перезагрузка приложения"),
    REBOOT_SERVER("Перезагрузка ОС"),
    PING_APP("Пинг сервера"),
    PING_ENDPOINT("Пинг эндпоинта"),
    CHECK_DB("Проверка БД"),
    GET_APP_LOGS("Скачивание логов приложения"),
    GET_SERVER_LOGS("Скачивание логов Tomcat");

    private final String description;

    TaskType(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
