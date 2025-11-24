package ru.gl.ms_cs.enums;

import com.fasterxml.jackson.annotation.JsonFormat;
import ru.gl.ms_cs.enums.common.UrlProvider;

@JsonFormat(shape = JsonFormat.Shape.OBJECT)
public enum ActionType implements UrlProvider {
    AGENT_CONNECTION_CHECK("Проверка связи с агентом", "/api/action/checkConnection"),
    AGENT_HEARTBEAT_CHECK("Проверка активности агента", "/api/action/checkHeartbeat"),
    AGENT_VERSION_CHECK("Проверка версии агента", "/api/action/checkVersion");

    private final String description;
    private final String url;

    ActionType(String description, String url) {
        this.description = description;
        this.url = url;
    }

    public String getDescription() {
        return description;
    }

    public String getName() {
        return name();
    }

    public String getUrl() {
        return url;
    }

    @Override
    public String getPath() {
        return url;
    }
}
