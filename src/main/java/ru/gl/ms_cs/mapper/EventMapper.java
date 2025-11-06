package ru.gl.ms_cs.mapper;

import org.springframework.stereotype.Component;
import ru.gl.ms_cs.dto.event.EventDto;
import ru.gl.ms_cs.dto.event.EventTypeDto;
import ru.gl.ms_cs.entity.Event;
import ru.gl.ms_cs.entity.Server;
import ru.gl.ms_cs.enums.EventType;
import ru.gl.ms_cs.exception.RecordNotFoundException;
import ru.gl.ms_cs.repository.ServerRep;

import java.time.LocalDateTime;

@Component
public class EventMapper {

    private final ServerRep serverRep;

    public EventMapper(ServerRep serverRep) {
        this.serverRep = serverRep;
    }

    public EventDto toDto(Event e) {
        return new EventDto(
                e.getId(),
                new EventTypeDto(e.getType().name(), e.getType().getDescription()),
                e.getServer().getId(),
                e.getServer().getName(),
                e.getCreated(),
                e.isSent()
        );
    }

    public Event toEntity(EventDto eventDto) {

        Server server = serverRep
                .findById(eventDto.getServerId())
                .orElseThrow(() -> new RecordNotFoundException("Сервер не найден"));

        return new Event(
                eventDto.getId(),
                EventType.getTypeByDto(eventDto.getType()),
                server,
                LocalDateTime.now(),
                false
        );
    }
}
