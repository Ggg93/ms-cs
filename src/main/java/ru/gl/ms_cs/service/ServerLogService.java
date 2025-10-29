package ru.gl.ms_cs.service;

import ru.gl.ms_cs.dto.server_log.ServerLogDto;

import java.util.List;

public interface ServerLogService {

    void logCreation(Object entity);

    void logUpdate(Object oldEntity, Object newEntity);

    void logDeletion(Object entity);

    List<ServerLogDto> getLogs();
}
