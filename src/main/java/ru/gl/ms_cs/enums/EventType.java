package ru.gl.ms_cs.enums;

public enum EventType {
    // общего характера
    NO_CONNECTION,

    // проверка эндпоинтов
    WRONG_ANSWER,

    // проверка состояния БД
    DB_LOCK,

    // агент: ошибки в логах
    APP_EXCEPTION,
    TOMCAT_EXCEPTION,

    // агент: плохое состояние ОС
    OS_MEMORY_LEAK,
    OS_HIGH_LOAD,

    // агент: нечто странное в логах
    STRANGE_BEHAVIOUR
}
