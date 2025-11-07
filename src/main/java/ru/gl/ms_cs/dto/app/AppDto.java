package ru.gl.ms_cs.dto.app;

import java.util.ArrayList;
import java.util.List;

public class AppDto {

    private Long id;
    private Long serverId;
    private String name;
    private String code;
    private String host;
    private String port;
    private String apiToken;
    private List<AppDirDto> dirs = new ArrayList<>();
    private List<AppEndpointDto> endpoints = new ArrayList<>();

    public AppDto(Long id,
                  Long serverId,
                  String name,
                  String code,
                  String host,
                  String port,
                  String apiToken) {
        this.id = id;
        this.serverId = serverId;
        this.name = name;
        this.code = code;
        this.host = host;
        this.port = port;
        this.apiToken = apiToken;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getServerId() {
        return serverId;
    }

    public void setServerId(Long serverId) {
        this.serverId = serverId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getHost() {
        return host;
    }

    public void setHost(String host) {
        this.host = host;
    }

    public String getPort() {
        return port;
    }

    public void setPort(String port) {
        this.port = port;
    }

    public String getApiToken() {
        return apiToken;
    }

    public void setApiToken(String apiToken) {
        this.apiToken = apiToken;
    }

    public List<AppDirDto> getDirs() {
        return dirs;
    }

    public void setDirs(List<AppDirDto> dirs) {
        this.dirs = dirs;
    }

    public List<AppEndpointDto> getEndpoints() {
        return endpoints;
    }

    public void setEndpoints(List<AppEndpointDto> endpoints) {
        this.endpoints = endpoints;
    }
}
