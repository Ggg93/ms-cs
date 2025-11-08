package ru.gl.ms_cs.service;

import org.springframework.data.domain.Page;
import ru.gl.ms_cs.dto.server_log.ServerLogDto;
import ru.gl.ms_cs.enums.ServerLogSortType;

import java.util.List;

public interface ServerLogService {

    void logCreation(Object entity);

    void logUpdate(Object oldEntity, Object newEntity);

    void logDeletion(Object entity);

    List<ServerLogDto> getLogs();

    List<ServerLogSortType> getSortTypes();

    Page<ServerLogDto> getLogsPaged(int page, int size, ServerLogSortType sortType);
}
