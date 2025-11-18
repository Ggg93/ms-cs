package ru.gl.ms_cs.enums;

public enum OperationType {
    ACTION("Действие"),
    TASK("Задача"),
    REPORT("Отчет");

    private final String description;

    OperationType(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
