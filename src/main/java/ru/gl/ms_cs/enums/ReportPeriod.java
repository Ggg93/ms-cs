package ru.gl.ms_cs.enums;

public enum ReportPeriod {
    TODAY(0, "За текущие сутки"),
    LAST_DAY(1, "За предыдущий день"),
    LAST_WEEK(2, "За предыдущую неделю"),
    LAST_MONTH(3, "За предыдущий месяц");

    private int code;
    private String description;

    ReportPeriod(int code, String description) {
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
