package ru.gl.ms_cs.mapper;

import org.springframework.stereotype.Component;
import ru.gl.ms_cs.dto.app.AppDirDto;
import ru.gl.ms_cs.entity.App;
import ru.gl.ms_cs.entity.AppDir;
import ru.gl.ms_cs.exception.RecordNotFoundException;
import ru.gl.ms_cs.repository.AppRep;

@Component
public class AppDirMapper {

    private final AppRep appRep;

    public AppDirMapper(AppRep appRep) {
        this.appRep = appRep;
    }

    public AppDirDto toDto(AppDir appDir) {
        return new AppDirDto(
                appDir.getId(),
                appDir.getApp().getId(),
                appDir.getDirectory());
    }

    public AppDir toEntity(AppDirDto dto) {
        App app = appRep
                .findById(dto.getAppId())
                .orElseThrow(() -> new RecordNotFoundException("приложение не найдено"));

        return new AppDir(
                dto.getId(),
                app,
                dto.getDirectory()
        );
    }
}
