package ru.gl.ms_cs.mapper;

import org.springframework.stereotype.Component;
import ru.gl.ms_cs.dto.event.EventDto;
import ru.gl.ms_cs.dto.event.EventTypeDto;
import ru.gl.ms_cs.entity.App;
import ru.gl.ms_cs.entity.Event;
import ru.gl.ms_cs.entity.Server;
import ru.gl.ms_cs.enums.EventType;
import ru.gl.ms_cs.exception.RecordNotFoundException;
import ru.gl.ms_cs.repository.AppRep;
import ru.gl.ms_cs.repository.ServerRep;
import ru.gl.ms_cs.util.StringUtils;

import java.time.LocalDateTime;

@Component
public class EventMapper {

    private final ServerRep serverRep;
    private final AppRep appRep;

    public EventMapper(ServerRep serverRep, AppRep appRep) {
        this.serverRep = serverRep;
        this.appRep = appRep;
    }

    public EventDto toDto(Event e) {
        return new EventDto(
                e.getId(),
                new EventTypeDto(e.getType().name(), e.getType().getDescription()),
                e.getServer() != null ? e.getServer().getId() : null,
                e.getServer() != null ? e.getServer().getName() : "",
                e.getCreated(),
                e.isSent(),
                e.getApp() != null ? e.getApp().getCode() : "",
                e.getApp() != null ? e.getApp().getName() : "",
                e.getNote()
        );
    }

    public Event toEntity(EventDto eventDto) {

        Server server = null;
        if (eventDto.getServerId() != null) {
            server = serverRep
                    .findById(eventDto.getServerId())
                    .orElseThrow(() -> new RecordNotFoundException("Сервер не найден"));
        }

        App app = null;
        if (!StringUtils.isNullOrEmpty(eventDto.getAppCode())) {
            app = appRep
                    .findByCode(eventDto.getAppCode())
                    .orElseThrow(() -> new RecordNotFoundException("Приложение не найдено"));
        }

        String note = StringUtils.trimToSize(eventDto.getNote(), 1024);

        return new Event(
                eventDto.getId(),
                EventType.getTypeByDto(eventDto.getType()),
                server,
                LocalDateTime.now(),
                false,
                app,
                note
        );
    }
}
