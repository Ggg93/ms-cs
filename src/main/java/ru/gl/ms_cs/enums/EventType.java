package ru.gl.ms_cs.enums;

import ru.gl.ms_cs.dto.event.EventTypeDto;

public enum EventType {
    // общего характера
    NO_CONNECTION("Отсутствие соединения"),

    // проверка эндпоинтов
    WRONG_ANSWER("Нештатный ответ эндпоинта"),

    // проверка состояния БД
    DB_LOCK("СУБД: превышено время ответа"),

    // агент: ошибки в логах
    APP_EXCEPTION("Приложение: ошибка в логах"),
    TOMCAT_EXCEPTION("Сервер приложений: ошибка в логах"),

    // агент: плохое состояние ОС
    OS_MEMORY_LEAK("ОС: высокая загруженность памяти"),
    OS_HIGH_LOAD("ОС: высокая загруженность ЦП"),

    // агент: нечто странное в логах
    STRANGE_BEHAVIOUR("Приложение: аномалия в логах");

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
