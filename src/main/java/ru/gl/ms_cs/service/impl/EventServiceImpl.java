package ru.gl.ms_cs.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.gl.ms_cs.dto.event.EventDto;
import ru.gl.ms_cs.dto.event.EventTypeDto;
import ru.gl.ms_cs.entity.Event;
import ru.gl.ms_cs.enums.EventType;
import ru.gl.ms_cs.mapper.EventMapper;
import ru.gl.ms_cs.repository.EventRep;
import ru.gl.ms_cs.service.EventService;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

@Service
public class EventServiceImpl implements EventService {

    private final EventRep eventRep;
    private final EventMapper eventMapper;

    @Autowired
    public EventServiceImpl(EventRep eventRep, EventMapper eventMapper) {
        this.eventRep = eventRep;
        this.eventMapper = eventMapper;
    }

    @Override
    public List<EventDto> getAll() {
        return eventRep.findAll().stream()
                .sorted(Comparator.comparing(Event::getCreated))
                .map(eventMapper::toDto)
                .toList();
    }

    @Override
    public List<EventTypeDto> getEventTypes() {
        return Arrays.stream(EventType.values())
                .map(type -> new EventTypeDto(type.name(), type.getDescription()))
                .toList();
    }
}
