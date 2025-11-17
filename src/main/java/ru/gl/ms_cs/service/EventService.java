package ru.gl.ms_cs.service;

import ru.gl.ms_cs.dto.event.EventDto;
import ru.gl.ms_cs.dto.event.EventTypeDto;

import java.util.List;

public interface EventService {

    List<EventDto> getAll();

    List<EventTypeDto> getEventTypes();


}
