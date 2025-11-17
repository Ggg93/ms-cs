package ru.gl.ms_cs.service;

import ru.gl.ms_cs.dto.app.AppDirDto;
import ru.gl.ms_cs.dto.app.AppDto;
import ru.gl.ms_cs.dto.app.AppEndpointDto;
import ru.gl.ms_cs.enums.HttpMethod;

import java.util.List;

public interface AppService {

    List<AppDto> getAllAppsByServerId(Long serverId);

    Long createApp(AppDto appDto);

    void updateApp(AppDto appDto);

    void deleteApp(Long appId);

    List<AppDirDto> getDirsByAppId(Long appId);

    Long createAppDir(AppDirDto appDirDto);

    void updateAppDir(AppDirDto appDirDto);

    void deleteAppDir(Long appDirId);

    List<AppEndpointDto> getEndpointsByAppId(Long appId);

    Long createAppEndpoint(AppEndpointDto appEndpointDto);

    void updateAppEndpoint(AppEndpointDto appEndpointDto);

    void deleteAppEndpoint(Long appEndpointId);

    AppDto getAppById(Long appId);

    List<HttpMethod> getHttpMethods();
}
