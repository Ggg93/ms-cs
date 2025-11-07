package ru.gl.ms_cs.mapper;

import org.springframework.stereotype.Component;
import ru.gl.ms_cs.dto.app.AppDto;
import ru.gl.ms_cs.entity.App;
import ru.gl.ms_cs.entity.AppDir;
import ru.gl.ms_cs.entity.AppEndpoint;
import ru.gl.ms_cs.entity.Server;
import ru.gl.ms_cs.exception.RecordNotFoundException;
import ru.gl.ms_cs.repository.AppDirRep;
import ru.gl.ms_cs.repository.AppEndpointRep;
import ru.gl.ms_cs.repository.ServerRep;

import java.util.List;

@Component
public class AppMapper {

    private final ServerRep serverRep;
    private final AppDirRep appDirRep;
    private final AppEndpointRep appEndpointRep;
    private final AppDirMapper dirMapper;
    private final AppEndpointMapper endpointMapper;

    public AppMapper(
            ServerRep serverRep,
            AppDirRep appDirRep,
            AppEndpointRep appEndpointRep,
            AppDirMapper dirMapper,
            AppEndpointMapper endpointMapper) {
        this.serverRep = serverRep;
        this.appDirRep = appDirRep;
        this.appEndpointRep = appEndpointRep;
        this.dirMapper = dirMapper;
        this.endpointMapper = endpointMapper;
    }

    public AppDto toDto(App app) {
        AppDto dto = new AppDto(
                app.getId(),
                app.getServer().getId(),
                app.getName(),
                app.getCode(),
                app.getHost(),
                app.getPort(),
                app.getApiToken()
        );

        List<AppDir> dirs = appDirRep.findAllByAppId(app.getId());
        List<AppEndpoint> endpoints = appEndpointRep.findAllByAppId(app.getId());

        dto.getDirs().addAll(dirs.stream().map(dirMapper::toDto).toList());
        dto.getEndpoints().addAll(endpoints.stream().map(endpointMapper::toDto).toList());

        return dto;
    }

    public App toEntity(AppDto dto) {
        Server server = serverRep
                .findById(dto.getServerId())
                .orElseThrow(() -> new RecordNotFoundException("Сервер не найден"));

        return new App(
                dto.getId(),
                server,
                dto.getName(),
                dto.getCode(),
                dto.getHost(),
                dto.getPort(),
                dto.getApiToken()
        );

    }
}
