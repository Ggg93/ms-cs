package ru.gl.ms_cs.enums;

public enum ReportFrequency {
    SINGLE("Однократно"),
    DAILY("Ежедневно"),
    WEEKLY("Еженедельно"),
    MONTHLY("Ежемесячно");

    private final String description;

    ReportFrequency(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
