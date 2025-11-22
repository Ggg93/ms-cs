package ru.gl.ms_cs.enums;

import com.fasterxml.jackson.annotation.JsonFormat;

@JsonFormat(shape = JsonFormat.Shape.OBJECT)
public enum OperationFilterType {
    ALL("Все операции", null),
    ACTION("Действия", OperationType.ACTION),
    TASK("Задачи", OperationType.TASK),
    REPORT("Отчеты", OperationType.REPORT);

    private final String description;
    private final OperationType operationType;

    OperationFilterType(String description, OperationType operationType) {
        this.description = description;
        this.operationType = operationType;
    }

    public String getDescription() {
        return description;
    }

    public OperationType getOperationType() {
        return operationType;
    }

    public String getName() {
        return name();
    }
}
