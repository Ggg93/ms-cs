package ru.gl.ms_cs.mapper;

import org.springframework.stereotype.Component;
import ru.gl.ms_cs.dto.action.ActionDto;
import ru.gl.ms_cs.entity.Action;
import ru.gl.ms_cs.entity.Server;
import ru.gl.ms_cs.exception.RecordNotFoundException;
import ru.gl.ms_cs.repository.ServerRep;

@Component
public class ActionMapper {
    private final ServerRep serverRep;

    public ActionMapper(ServerRep serverRep) {
        this.serverRep = serverRep;
    }

    public ActionDto toDto(Action action) {
        return new ActionDto(
                action.getId(),
                action.getType(),
                action.getServer().getId(),
                action.getFrequency(),
                action.isActive(),
                action.getAdditionalInfo(),
                action.getCreated(),
                action.getLastRun()
        );
    }

    public Action toEntity(ActionDto action) {
        Server server = serverRep
                .findById(action.getServerId())
                .orElseThrow(() -> new RecordNotFoundException("Сервер не найден"));

        return new Action(
                action.getId(),
                action.getType(),
                server,
                action.getFrequency(),
                action.isActive(),
                action.getAdditionalInfo(),
                action.getCreated(),
                action.getLastRun()
        );
    }
}
