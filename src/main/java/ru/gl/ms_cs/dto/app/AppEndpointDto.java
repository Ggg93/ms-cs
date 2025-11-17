package ru.gl.ms_cs.dto.app;

import ru.gl.ms_cs.enums.HttpMethod;

public class AppEndpointDto {

    private Long id;
    private Long appId;
    private String endpoint;
    private HttpMethod httpMethod;
    private boolean isHealthEndpoint;

    public AppEndpointDto(Long id, Long appId, String endpoint, HttpMethod httpMethod, boolean isHealthEndpoint) {
        this.id = id;
        this.appId = appId;
        this.endpoint = endpoint;
        this.httpMethod = httpMethod;
        this.isHealthEndpoint = isHealthEndpoint;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getAppId() {
        return appId;
    }

    public void setAppId(Long appId) {
        this.appId = appId;
    }

    public String getEndpoint() {
        return endpoint;
    }

    public void setEndpoint(String endpoint) {
        this.endpoint = endpoint;
    }

    public HttpMethod getHttpMethod() {
        return httpMethod;
    }

    public void setHttpMethod(HttpMethod httpMethod) {
        this.httpMethod = httpMethod;
    }

    public boolean isHealthEndpoint() {
        return isHealthEndpoint;
    }

    public void setHealthEndpoint(boolean healthEndpoint) {
        isHealthEndpoint = healthEndpoint;
    }
}
