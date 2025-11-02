package ru.gl.ms_cs.mapper;

import org.springframework.stereotype.Component;
import ru.gl.ms_cs.dto.event.EventDto;
import ru.gl.ms_cs.dto.event.EventTypeDto;
import ru.gl.ms_cs.entity.Event;

@Component
public class EventMapper {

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
}
