package ru.gl.ms_cs.enums;

public enum ReportType {
    // сервисные
    LOST_CONNECTION(1, "Потеря соединения"),

    // бизнес-отчеты
    NEW_USERS(10, "Регистрации новых пользователей"),
    TRX_SALES(11, "ТРНЗ_продажи");

    private int code;
    private String description;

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
