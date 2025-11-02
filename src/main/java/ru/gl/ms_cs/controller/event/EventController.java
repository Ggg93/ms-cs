package ru.gl.ms_cs.controller.event;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.gl.ms_cs.dto.event.EventDto;
import ru.gl.ms_cs.dto.event.EventTypeDto;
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
}
