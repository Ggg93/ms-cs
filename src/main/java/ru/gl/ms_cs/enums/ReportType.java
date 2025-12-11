package ru.gl.ms_cs.enums;

public enum ReportType {
    // сервисные
    EVENTS_REPORT(1, "Отчет по событиям");

    // бизнес-отчеты
//    NEW_USERS(10, "Регистрации новых пользователей"),
//    TRX_SALES(11, "ТРНЗ_продажи");

    private final int code;
    private final String description;

    ReportType(int code, String description) {
        this.code = code;
        this.description = description;
    }

    public int getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }
}
