package ru.gl.ms_cs.dto.app;

public class AppEndpointDto {

    private Long id;
    private Long appId;
    private String endpoint;

    public AppEndpointDto(Long id, Long appId, String endpoint) {
        this.id = id;
        this.appId = appId;
        this.endpoint = endpoint;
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
}
