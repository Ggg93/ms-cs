package ru.gl.ms_cs.service;

import org.springframework.data.domain.Page;
import ru.gl.ms_cs.dto.auth.LoginRequestDto;
import ru.gl.ms_cs.dto.event.EventDto;
import ru.gl.ms_cs.dto.event.EventTypeDto;
import ru.gl.ms_cs.entity.Event;
import ru.gl.ms_cs.enums.EventSortType;

import java.util.List;

public interface EventService {

    List<EventDto> getAll();

    List<EventTypeDto> getEventTypes();

    List<EventSortType> getSortTypes();

    Page<EventDto> getEventsPaged(int page, int size, EventSortType sortType);

    Event createEvent(EventDto eventDto);

    void markEventDeliveryCompleted(Long eventId);

    EventDto getEventById(Long id);

    void createAuthorizationEvent(LoginRequestDto request, boolean successful);
}
