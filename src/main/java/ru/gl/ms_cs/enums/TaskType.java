package ru.gl.ms_cs.enums;

import ru.gl.ms_cs.enums.common.UrlProvider;

public enum TaskType implements UrlProvider {
    GET_APP_LOGS("Скачивание логов приложения", "/api/task/offerTask");

    private final String description;
    private final String url;

    TaskType(String description, String url) {
        this.description = description;
        this.url = url;
    }

    public String getDescription() {
        return description;
    }

    public String getUrl() {
        return url;
    }

    @Override
    public String getPath() {
        return url;
    }
}
