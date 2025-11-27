package ru.gl.ms_cs.controller.user;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.gl.ms_cs.dto.user.UserToEventConfigDto;
import ru.gl.ms_cs.dto.user.UserToEventConfigFlagsBoxDto;
import ru.gl.ms_cs.service.UserToEventConfigService;

import java.util.List;

@RestController
@RequestMapping("/api/user_to_event_configs_binding")
public class UserToEventConfigController {

    private static final Logger log = LoggerFactory.getLogger(UserToEventConfigController.class);
    private final UserToEventConfigService service;

    public UserToEventConfigController(UserToEventConfigService service) {
        this.service = service;
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<UserToEventConfigDto>> getAll() {
        log.info("getAll");
        List<UserToEventConfigDto> bindings = service.getAll();
        return ResponseEntity.ok(bindings);
    }

    @PatchMapping("/updateFlags")
    public ResponseEntity<?> updateFlags(@RequestBody List<UserToEventConfigFlagsBoxDto> flagsBox) {
        log.info("updateFlags: id={}", flagsBox.isEmpty() ? "-" : flagsBox.get(0).getUserId());
        service.updateFlags(flagsBox);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/getByUser/{userId}")
    public ResponseEntity<List<UserToEventConfigDto>> getByUser(@PathVariable Long userId) {
        log.info("getByUser: userId={}", userId);
        List<UserToEventConfigDto> bindings = service.getByUser(userId);
        return ResponseEntity.ok(bindings);
    }
}
