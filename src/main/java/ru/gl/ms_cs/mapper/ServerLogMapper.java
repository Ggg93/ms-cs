package ru.gl.ms_cs.mapper;

import org.springframework.stereotype.Component;
import ru.gl.ms_cs.dto.server_log.ServerLogDto;
import ru.gl.ms_cs.entity.ServerLog;

@Component
public class ServerLogMapper {

    public ServerLogDto toDto(ServerLog log) {
        return new ServerLogDto(log.getId(),
                log.getTableName(),
                log.getTableId(),
                log.getFieldName(),
                log.getOldValue(),
                log.getNewValue(),
                log.getType().name(),
                log.getTimestamp());
    }
}
