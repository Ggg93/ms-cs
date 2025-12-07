package ru.gl.ms_cs.enums;

import ru.gl.ms_cs.dto.event.EventTypeDto;

public enum EventType {

    // проверка эндпоинтов
    ENDPOINT_ISSUE("Эндпоинт: ошибка", 30, 0),

    // проверка состояния БД
    HEALTH_ISSUE("Health-эндпоинт: ошибка", 5, 0),

    // агент: ошибки в логах
    APP_EXCEPTION("Приложение: ошибка в логах", 15, 0),

    // агент: плохое состояние ОС
    OS_MEMORY_LEAK("ОС: высокая загруженность памяти", 30, 90),
    OS_HIGH_LOAD("ОС: высокая загруженность ЦП", 30, 90),

    // ЦС: события, генерируемые при выполнении действий ЦС
    AGENT_DISCONNECTED("ЦС: отсутствует связь с агентом", 0, 0),
    AGENT_BAD_HEALTH("ЦС: агент не выполняет работу", 0, 0),
    AGENT_OLD_VERSION("ЦС: версия агента устарела", 0, 0),
    TASK_FAILED("ЦС: не удалось выполнить задачу", 0, 0),
    AUTH_FAILED("ЦС-ПУ: неудачная попытка авторизации", 0, 0),
    AUTH_SUCCESS("ЦС-ПУ: успешная авторизация", 0, 0);

    private final String description;
    private final Integer frequency;
    private final Integer thresholdValue;

    EventType(String description, Integer frequency, Integer thresholdValue) {
        this.description = description;
        this.frequency = frequency;
        this.thresholdValue = thresholdValue;
    }

    public static EventType getTypeByDto(EventTypeDto type) {
        return EventType.valueOf(type.getName());
    }

    public String getDescription() {
        return description;
    }

    public Integer getFrequency() {
        return frequency;
    }

    public Integer getThresholdValue() {
        return thresholdValue;
    }
}
