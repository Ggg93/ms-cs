package ru.gl.ms_cs.enums;

public enum TaskStatus {
    CREATED("Создана"),
    IN_WORK("Выполняется"),
    DONE("Завершена успешно"),
    ERROR("Завершена неудачно");

    private final String description;

    TaskStatus(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
