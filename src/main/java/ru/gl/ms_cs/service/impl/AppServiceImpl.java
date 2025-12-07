package ru.gl.ms_cs.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.gl.ms_cs.dto.app.AppDirDto;
import ru.gl.ms_cs.dto.app.AppDto;
import ru.gl.ms_cs.dto.app.AppEndpointDto;
import ru.gl.ms_cs.entity.App;
import ru.gl.ms_cs.entity.AppDir;
import ru.gl.ms_cs.entity.AppEndpoint;
import ru.gl.ms_cs.enums.HttpMethod;
import ru.gl.ms_cs.exception.BadRequestException;
import ru.gl.ms_cs.exception.ConflictException;
import ru.gl.ms_cs.exception.RecordNotFoundException;
import ru.gl.ms_cs.mapper.AppDirMapper;
import ru.gl.ms_cs.mapper.AppEndpointMapper;
import ru.gl.ms_cs.mapper.AppMapper;
import ru.gl.ms_cs.repository.AppDirRep;
import ru.gl.ms_cs.repository.AppEndpointRep;
import ru.gl.ms_cs.repository.AppRep;
import ru.gl.ms_cs.service.AppService;
import ru.gl.ms_cs.service.SecurityService;
import ru.gl.ms_cs.service.ServerLogService;
import ru.gl.ms_cs.util.StringUtils;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

@Service
public class AppServiceImpl implements AppService {

    private final SecurityService securityService;
    private final AppRep appRep;
    private final AppDirRep appDirRep;
    private final AppEndpointRep appEndpointRep;
    private final AppMapper appMapper;
    private final AppDirMapper appDirMapper;
    private final AppEndpointMapper appEndpointMapper;
    private final ServerLogService logService;

    public AppServiceImpl(
            SecurityService securityService,
            AppRep appRep,
            AppDirRep appDirRep,
            AppEndpointRep appEndpointRep,
            AppMapper appMapper,
            AppDirMapper appDirMapper,
            AppEndpointMapper appEndpointMapper,
            ServerLogService logService) {
        this.securityService = securityService;
        this.appRep = appRep;
        this.appDirRep = appDirRep;
        this.appEndpointRep = appEndpointRep;
        this.appMapper = appMapper;
        this.appDirMapper = appDirMapper;
        this.appEndpointMapper = appEndpointMapper;
        this.logService = logService;
    }

    @Override
    public List<AppDto> getAllAppsByServerId(Long serverId) {
        return appRep.findAllByServerId(serverId)
                .stream()
                .sorted(Comparator.comparing(App::getId))
                .map(appMapper::toDto)
                .toList();
    }

    @Override
    public AppDto getAppById(Long appId) {
        App app = appRep.findById(appId).orElseThrow(() -> new RecordNotFoundException("Приложение не найдено"));
        return appMapper.toDto(app);
    }

    @Override
    public Long createApp(AppDto appDto) {
        securityService.ensureAdmin();
        validateApp(appDto);

        appDto.setCode(UUID.randomUUID().toString());

        App app = appMapper.toEntity(appDto);
        appRep.save(app);

        logService.logCreation(app);
        return app.getId();
    }


    @Override
    public void updateApp(AppDto appDto) {
        securityService.ensureAdmin();
        validateApp(appDto);

        App app = appRep
                .findById(appDto.getId())
                .orElseThrow(() -> new RecordNotFoundException("Не найден объект"));
        App appBeforeChanges = new App(app);

        app.setName(appDto.getName());
        app.setCode(appDto.getCode());
        app.setHost(appDto.getHost());
        app.setPort(appDto.getPort());
        app.setApiToken(appDto.getApiToken());

        appRep.save(app);

        logService.logUpdate(appBeforeChanges, app);
    }

    @Override
    public void deleteApp(Long appId) {
        securityService.ensureAdmin();

        App app = appRep
                .findById(appId)
                .orElseThrow(() -> new RecordNotFoundException("Не найден объект"));
        appRep.delete(app);

        logService.logDeletion(app);
    }

    @Override
    public Long createAppDir(AppDirDto appDirDto) {
        securityService.ensureAdmin();
        validateAppDir(appDirDto);

        AppDir appDir = appDirMapper.toEntity(appDirDto);
        appDirRep.save(appDir);

        logService.logCreation(appDir);
        return appDir.getId();
    }


    @Override
    public void updateAppDir(AppDirDto appDirDto) {
        securityService.ensureAdmin();
        validateAppDir(appDirDto);

        AppDir appDirBeforeChanges = appDirRep
                .findById(appDirDto.getId())
                .orElseThrow(() -> new RecordNotFoundException("Не найден объект"));
        AppDir appDir = appDirMapper.toEntity(appDirDto);
        appDirRep.save(appDir);

        logService.logUpdate(appDirBeforeChanges, appDir);
    }

    @Override
    public void deleteAppDir(Long appDirId) {
        securityService.ensureAdmin();

        AppDir appDir = appDirRep
                .findById(appDirId)
                .orElseThrow(() -> new RecordNotFoundException("Не найден объект"));
        appDirRep.delete(appDir);

        logService.logDeletion(appDir);
    }

    @Override
    public Long createAppEndpoint(AppEndpointDto appEndpointDto) {
        securityService.ensureAdmin();
        validateAppEndpoint(appEndpointDto);

        AppEndpoint appEndpoint = appEndpointMapper.toEntity(appEndpointDto);
        appEndpointRep.save(appEndpoint);

        logService.logCreation(appEndpoint);
        return appEndpoint.getId();
    }


    @Override
    public void updateAppEndpoint(AppEndpointDto appEndpointDto) {
        securityService.ensureAdmin();
        validateAppEndpoint(appEndpointDto);

        AppEndpoint appEndpointBeforeChanges = appEndpointRep
                .findById(appEndpointDto.getId())
                .orElseThrow(() -> new RecordNotFoundException("Не найден объект"));
        AppEndpoint appEndpoint = appEndpointMapper.toEntity(appEndpointDto);
        appEndpointRep.save(appEndpoint);

        logService.logUpdate(appEndpointBeforeChanges, appEndpoint);
    }

    @Override
    public void deleteAppEndpoint(Long appEndpointId) {
        securityService.ensureAdmin();

        AppEndpoint appEndpoint = appEndpointRep
                .findById(appEndpointId)
                .orElseThrow(() -> new RecordNotFoundException("Не найден объект"));
        appEndpointRep.delete(appEndpoint);

        logService.logDeletion(appEndpoint);
    }

    @Override
    public List<AppDirDto> getDirsByAppId(Long appId) {
        return appDirRep.findAllByAppId(appId).stream()
                .sorted(Comparator.comparing(AppDir::getId))
                .map(appDirMapper::toDto)
                .toList();
    }

    @Override
    public List<AppEndpointDto> getEndpointsByAppId(Long appId) {
        return appEndpointRep.findAllByAppId(appId).stream()
                .sorted(Comparator.comparing(AppEndpoint::getId))
                .map(appEndpointMapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    @Override
    public List<HttpMethod> getHttpMethods() {
        return Arrays.stream(HttpMethod.values()).toList();
    }

    private void validateApp(AppDto appDto) {
        if (appDto == null) throw new BadRequestException("Отсутствует объект");
        if (appDto.getServerId() == null) throw new BadRequestException("Не указан сервер");
        if (StringUtils.isNullOrEmpty(appDto.getName())) throw new BadRequestException("Не указано имя");
    }

    private void validateAppDir(AppDirDto dir) {
        if (dir == null) throw new BadRequestException("Отсутствует объект");
        if (dir.getAppId() == null) throw new BadRequestException("Не указано приложение");
        if (StringUtils.isNullOrEmpty(dir.getDirectory())) throw new BadRequestException("Не указана директория");

        if (dir.getAppId() != null && appDirRep.existsByAppIdAndDirectory(
                dir.getAppId(),
                dir.getDirectory())) {
            throw new ConflictException("У приложения уже существует такая директория");
        }
    }

    private void validateAppEndpoint(AppEndpointDto endpoint) {
        if (endpoint == null) throw new BadRequestException("Отсутствует объект");
        if (endpoint.getAppId() == null) throw new BadRequestException("Не указано приложение");
        if (StringUtils.isNullOrEmpty(endpoint.getEndpoint()))
            throw new BadRequestException("Не указан эндпоинт");

        if (endpoint.getAppId() != null && appEndpointRep.existsByAppIdAndEndpointAndIdNot(
                endpoint.getAppId(),
                endpoint.getEndpoint(),
                endpoint.getId())) {
            throw new ConflictException("У приложения уже существует такой эндпоинт");
        }
    }
}
