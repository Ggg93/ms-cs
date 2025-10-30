package ru.gl.ms_cs.controller.action;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.gl.ms_cs.dto.action.ActionDto;
import ru.gl.ms_cs.dto.action.ActionTypeDto;
import ru.gl.ms_cs.service.ActionService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/action")
public class ActionController {

    private static final Logger log = LoggerFactory.getLogger(ActionController.class);
    private final ActionService actionService;

    public ActionController(ActionService actionService) {
        this.actionService = actionService;
    }

    @GetMapping("/getAll")
    public ResponseEntity<?> getAll() {
        log.info("getAll");
        List<ActionDto> actions = actionService.getAll();
        return ResponseEntity.ok(actions);
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<?> get(@PathVariable Long id) {
        log.info("get: id={}", id);
        ActionDto action = actionService.get(id);
        return ResponseEntity.ok(action);
    }

    @PostMapping("/create")
    public ResponseEntity<?> create(@RequestBody ActionDto action) {
        log.info("create: serverId={}, type={}, freq={}", action.getServerId(), action.getType(), action.getFrequency());
        Long id = actionService.create(action);
        return ResponseEntity.ok(id);
    }

    @PutMapping("/update")
    public ResponseEntity<?> update(@RequestBody ActionDto action) {
        log.info("update: serverId={}, type={}, freq={}", action.getServerId(), action.getType(), action.getFrequency());
        actionService.update(action);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        log.info("delete: id={}", id);
        actionService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/getActionTypes")
    public ResponseEntity<List<ActionTypeDto>> getActionTypes() {
        log.info("getActionTypes");
        List<ActionTypeDto> actionTypes = actionService.getActionTypes();
        return ResponseEntity.ok(actionTypes);
    }
}
