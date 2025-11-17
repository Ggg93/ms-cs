package ru.gl.ms_cs.enums;

import ru.gl.ms_cs.dto.event.EventTypeDto;

public enum EventType {

    // проверка эндпоинтов
    ENDPOINT_ISSUE("Эндпоинт: ошибка"),

    // проверка состояния БД
    HEALTH_ISSUE("Health-эндпоинт: ошибка"),

    // агент: ошибки в логах
    APP_EXCEPTION("Приложение: ошибка в логах"),

    // агент: плохое состояние ОС
    OS_MEMORY_LEAK("ОС: высокая загруженность памяти"),
    OS_HIGH_LOAD("ОС: высокая загруженность ЦП");

    private final String description;

    EventType(String description) {
        this.description = description;
    }

    public static EventType getTypeByDto(EventTypeDto type) {
        return EventType.valueOf(type.getName());
    }

    public String getDescription() {
        return description;
    }
}
