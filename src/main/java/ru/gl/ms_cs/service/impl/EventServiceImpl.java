package ru.gl.ms_cs.service.impl;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.gl.ms_cs.dto.event.EventDto;
import ru.gl.ms_cs.dto.event.EventTypeDto;
import ru.gl.ms_cs.entity.Event;
import ru.gl.ms_cs.enums.EventSortType;
import ru.gl.ms_cs.enums.EventType;
import ru.gl.ms_cs.mapper.EventMapper;
import ru.gl.ms_cs.repository.EventRep;
import ru.gl.ms_cs.service.EventService;
import ru.gl.ms_cs.service.SecurityService;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

@Service
public class EventServiceImpl implements EventService {

    private final EventRep eventRep;
    private final EventMapper eventMapper;
    private final SecurityService securityService;

    public EventServiceImpl(EventRep eventRep, EventMapper eventMapper, SecurityService securityService) {
        this.eventRep = eventRep;
        this.eventMapper = eventMapper;
        this.securityService = securityService;
    }

    @Transactional(readOnly = true)
    @Override
    public List<EventDto> getAll() {
        return eventRep.findAll().stream()
                .sorted(Comparator.comparing(Event::getCreated))
                .map(eventMapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    @Override
    public List<EventTypeDto> getEventTypes() {
        return Arrays.stream(EventType.values())
                .map(type -> new EventTypeDto(type.name(), type.getDescription()))
                .toList();
    }

    @Transactional(readOnly = true)
    @Override
    public List<EventSortType> getSortTypes() {
        return Arrays.stream(EventSortType.values()).toList();
    }

    @Transactional(readOnly = true)
    @Override
    public Page<EventDto> getEventsPaged(int page, int size, EventSortType sortType) {
        securityService.ensureAdmin();

        Sort sort = switch (sortType) {
            case ID_ASC -> Sort.by("id").ascending();
            case ID_DESC -> Sort.by("id").descending();
        };

        PageRequest pageRequest = PageRequest.of(page, size, sort);
        Page<Event> responsePage = eventRep.findAll(pageRequest);
        return responsePage.map(eventMapper::toDto);
    }
}
