package ru.gl.ms_cs.controller.event;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.gl.ms_cs.dto.action.ActionDto;
import ru.gl.ms_cs.dto.event.EventDto;
import ru.gl.ms_cs.dto.event.EventTypeDto;
import ru.gl.ms_cs.enums.EventSortType;
import ru.gl.ms_cs.service.EventService;

import java.util.List;

@RestController
@RequestMapping("/api/event")
public class EventController {

    private static final Logger log = LoggerFactory.getLogger(EventController.class);
    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    @GetMapping("/getEvent/{id}")
    public ResponseEntity<EventDto> getEvent(@PathVariable Long id) {
        log.info("getEvent: id={}", id);
        EventDto event = eventService.getEventById(id);
        return ResponseEntity.ok(event);
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<EventDto>> getAll() {
        log.info("getAll");
        List<EventDto> events = eventService.getAll();
        return ResponseEntity.ok(events);
    }

    @GetMapping("/getEventTypes")
    public ResponseEntity<List<EventTypeDto>> getEventTypes() {
        log.info("getEventTypes");
        List<EventTypeDto> eventTypes = eventService.getEventTypes();
        return ResponseEntity.ok(eventTypes);
    }

    @GetMapping("/getSortTypes")
    public ResponseEntity<List<EventSortType>> getSortTypes() {
        log.info("getSortTypes");
        List<EventSortType> sortTypes = eventService.getSortTypes();
        return ResponseEntity.ok(sortTypes);
    }

    @GetMapping("/getEventsPaged")
    public ResponseEntity<Page<EventDto>> getEventsPaged(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "ID_DESC") EventSortType sortType) {
        log.info("getEventsPaged: page={}, size={}, sortType={}", page, size, sortType);
        Page<EventDto> sessions = eventService.getEventsPaged(page, size, sortType);
        return ResponseEntity.ok(sessions);
    }
}
