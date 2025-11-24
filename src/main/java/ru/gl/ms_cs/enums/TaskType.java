package ru.gl.ms_cs.enums;

public enum TaskType {
    GET_APP_LOGS("Скачивание логов приложения");

    private final String description;

    TaskType(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
