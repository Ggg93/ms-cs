package ru.gl.ms_cs.mapper;

import org.springframework.stereotype.Component;
import ru.gl.ms_cs.dto.app.AppEndpointDto;
import ru.gl.ms_cs.entity.App;
import ru.gl.ms_cs.entity.AppEndpoint;
import ru.gl.ms_cs.exception.RecordNotFoundException;
import ru.gl.ms_cs.repository.AppRep;

@Component
public class AppEndpointMapper {

    private final AppRep appRep;

    public AppEndpointMapper(AppRep appRep) {
        this.appRep = appRep;
    }

    public AppEndpointDto toDto(AppEndpoint appEndpoint) {
        return new AppEndpointDto(
                appEndpoint.getId(),
                appEndpoint.getApp().getId(),
                appEndpoint.getEndpoint(),
                appEndpoint.getHttpMethod(),
                appEndpoint.isHealthEndpoint()
        );
    }

    public AppEndpoint toEntity(AppEndpointDto dto) {
        App app = appRep
                .findById(dto.getAppId())
                .orElseThrow(() -> new RecordNotFoundException("Приложение не найдено"));

        return new AppEndpoint(
                dto.getId(),
                app,
                dto.getEndpoint(),
                dto.getHttpMethod(),
                dto.isHealthEndpoint()
        );
    }
}
