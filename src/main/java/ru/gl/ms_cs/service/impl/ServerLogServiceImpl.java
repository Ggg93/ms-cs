package ru.gl.ms_cs.service.impl;

import org.hibernate.Hibernate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.gl.ms_cs.dto.server_log.ServerLogDto;
import ru.gl.ms_cs.entity.ServerLog;
import ru.gl.ms_cs.enums.ConfigType;
import ru.gl.ms_cs.enums.ServerLogOperationType;
import ru.gl.ms_cs.enums.ServerLogSortType;
import ru.gl.ms_cs.mapper.ServerLogMapper;
import ru.gl.ms_cs.repository.ServerLogRep;
import ru.gl.ms_cs.service.ConfigService;
import ru.gl.ms_cs.service.SecurityService;
import ru.gl.ms_cs.service.ServerLogService;

import java.lang.reflect.Field;
import java.time.LocalDateTime;
import java.util.*;

@Service
public class ServerLogServiceImpl implements ServerLogService {

    private static final Logger log = LoggerFactory.getLogger(ServerLogServiceImpl.class);
    private final ServerLogRep serverLogRep;
    private final SecurityService securityService;
    private final ServerLogMapper mapper;
    private final ConfigService configService;

    public ServerLogServiceImpl(
            ServerLogRep serverLogRep,
            SecurityService securityService,
            ServerLogMapper mapper,
            ConfigService configService) {
        this.serverLogRep = serverLogRep;
        this.securityService = securityService;
        this.mapper = mapper;
        this.configService = configService;
    }

    @Transactional(readOnly = true)
    @Override
    public List<ServerLogDto> getLogs() {
        securityService.ensureAdmin();

        return serverLogRep.findAll().stream()
                .sorted(Comparator.comparing(ServerLog::getId))
                .map(log -> mapper.toDto(log))
                .toList();
    }

    @Transactional(readOnly = true)
    @Override
    public List<ServerLogSortType> getSortTypes() {
        return Arrays.stream(ServerLogSortType.values()).toList();
    }

    @Transactional
    @Override
    public void logCreation(Object entity) {
        if (configService.getBooleanValue(ConfigType.JPA_LOGS_ENABLED.getKey())) {
            saveLog(entity, null, ServerLogOperationType.CREATION);
        }
    }

    @Transactional
    @Override
    public void logUpdate(Object oldEntity, Object newEntity) {
        if (configService.getBooleanValue(ConfigType.JPA_LOGS_ENABLED.getKey())) {
            saveLog(newEntity, oldEntity, ServerLogOperationType.UPDATE);
        }
    }

    @Transactional
    @Override
    public void logDeletion(Object entity) {
        if (configService.getBooleanValue(ConfigType.JPA_LOGS_ENABLED.getKey())) {
            ServerLog log = new ServerLog();

            log.setTableName(entity.getClass().getSimpleName());
            log.setTableId(getEntityId(entity));
            log.setType(ServerLogOperationType.DELETION);
            log.setTimestamp(LocalDateTime.now());

            serverLogRep.save(log);
        }
    }

    @Transactional(readOnly = true)
    @Override
    public Page<ServerLogDto> getLogsPaged(int page, int size, ServerLogSortType sortType) {
        securityService.ensureSupport();

        Sort sort = switch (sortType) {
            case ID_ASC -> Sort.by("id").ascending();
            case ID_DESC -> Sort.by("id").descending();
        };

        Pageable pageable = PageRequest.of(page, size, sort);
        Page<ServerLog> pageResult = serverLogRep.findAll(pageable);
        return pageResult.map(mapper::toDto);
    }

    private void saveLog(Object newObj, Object oldObj, ServerLogOperationType type) {
        newObj = Hibernate.unproxy(newObj);
        oldObj = Hibernate.unproxy(oldObj);
        String tableName = newObj.getClass().getSimpleName();
        Long tableId = getEntityId(newObj);

        try {
            List<ServerLog> logs = new ArrayList<>();
            for (Field field : newObj.getClass().getDeclaredFields()) {
                field.setAccessible(true);

                Object newVal = field.get(newObj);
                Object oldVal = oldObj != null ? field.get(oldObj) : null;

                boolean isChanged = !Objects.equals(
                        newVal != null ? newVal.toString() : null,
                        oldVal != null ? oldVal.toString() : null
                );

                String newValString = convertValue(newVal);
                String oldValString = convertValue(oldVal);

                if (type == ServerLogOperationType.CREATION || isChanged) {
                    ServerLog log = new ServerLog();
                    log.setTableId(tableId);
                    log.setTableName(tableName);
                    log.setFieldName(field.getName());
                    log.setOldValue(oldValString);
                    log.setNewValue(newValString);
                    log.setType(type);
                    log.setTimestamp(LocalDateTime.now());

                    logs.add(log);
                }
            }

            serverLogRep.saveAll(logs);
        } catch (IllegalAccessException ex) {
            log.error("Не удалось сохранить логи операций", ex);
        }
    }

    private String convertValue(Object value) {
        if (value == null) return null;

        if (value.getClass().isAnnotationPresent(jakarta.persistence.Entity.class)) {
            try {
                Field idField = Arrays.stream(value.getClass().getDeclaredFields())
                        .filter(f -> f.isAnnotationPresent(jakarta.persistence.Id.class))
                        .findFirst()
                        .orElse(null);

                if (idField != null) {
                    idField.setAccessible(true);
                    Object idValue = idField.get(value);
                    return value.getClass().getSimpleName() + "(id=" + idValue + ")";
                }

            } catch (Exception ignored) {
                log.error("Не удалось найти поле id", ignored);
            }
        }

        if (value instanceof Enum<?>) return ((Enum<?>) value).name();

        if (value instanceof Collection<?>) return "Collection(" + ((Collection<?>) value).size() + ")";

        return value.toString();
    }

    private Long getEntityId(Object entity) {
        try {
            Field idField = entity.getClass().getDeclaredField("id");
            idField.setAccessible(true);
            Object id = idField.get(entity);
            return id != null ? Long.parseLong(id.toString()) : null;
        } catch (Exception ex) {
            log.error("Не удалось определить id записи", ex);
            return null;
        }
    }
}
