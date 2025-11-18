package ru.gl.ms_cs.enums;

public enum ActionType {
    AGENT_CONNECTION_CHECK("Проверка связи с агентом"),
    AGENT_HEARTBEAT_CHECK("Проверка активности агента"),
    AGENT_VERSION_CHECK("Проверка версии агента");

    private final String description;

    ActionType(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
