package ru.gl.ms_cs.controller.event;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.gl.ms_cs.dto.event.EventConfigDto;
import ru.gl.ms_cs.service.EventConfigService;

import java.util.List;

@RestController
@RequestMapping("/api/event_config")
public class EventConfigController {

    private static final Logger log = LoggerFactory.getLogger(EventConfigController.class);
    private final EventConfigService eventConfigService;

    public EventConfigController(EventConfigService eventConfigService) {
        this.eventConfigService = eventConfigService;
    }

    @GetMapping("/getAll")
    public ResponseEntity<?> getAll() {
        log.info("getAll");
        List<EventConfigDto> configs = eventConfigService.getAll();
        return ResponseEntity.ok(configs);
    }

    @PatchMapping("/setEmailActive/{id}/{isActive}")
    public ResponseEntity<?> setEmailActive(
            @PathVariable Long id,
            @PathVariable boolean isActive) {
        log.info("setEmailActive: id={}, isActive={}", id, isActive);
        eventConfigService.setEmailActive(id, isActive);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/setAppActive/{id}/{isActive}")
    public ResponseEntity<?> setAppActive(
            @PathVariable Long id,
            @PathVariable boolean isActive) {
        log.info("setAppActive: id={}, isActive={}", id, isActive);
        eventConfigService.setAppActive(id, isActive);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/setBotActive/{id}/{isActive}")
    public ResponseEntity<?> setBotActive(
            @PathVariable Long id,
            @PathVariable boolean isActive) {
        log.info("setBotActive: id={}, isActive={}", id, isActive);
        eventConfigService.setBotActive(id, isActive);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/updateAll")
    public ResponseEntity<Void> updateAll(
            @RequestBody List<EventConfigDto> configs) {
        log.info("updateAll: size={}", configs.size());
        eventConfigService.updateAll(configs);
        return ResponseEntity.noContent().build();
    }
}
