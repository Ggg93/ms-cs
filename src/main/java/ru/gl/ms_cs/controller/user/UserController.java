package ru.gl.ms_cs.controller.user;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.gl.ms_cs.dto.user.RegisterPushTokenRequest;
import ru.gl.ms_cs.dto.user.UserDto;
import ru.gl.ms_cs.service.UserService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/user")
public class UserController {

    private static final Logger log = LoggerFactory.getLogger(UserController.class);
    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/getUsers")
    public ResponseEntity<?> getUsers() {
        log.info("getUsers");
        List<UserDto> users = userService.getUsers();
        return ResponseEntity.ok(users);
    }

    @GetMapping("/getUser/{id}")
    public ResponseEntity<?> getUser(@PathVariable Long id) {
        log.info("getUser: id={}", id);
        UserDto user = userService.getUser(id);
        return ResponseEntity.ok(user);
    }

    @PostMapping("/createUser")
    public ResponseEntity<?> createUser(@RequestBody UserDto user) {
        log.info("createUser: login={}, email={}", user.getLogin(), user.getEmail());
        Long id = userService.createUser(user);
        return ResponseEntity.ok(id);
    }

    @PutMapping("/updateUser")
    public ResponseEntity<?> updateUser(@RequestBody UserDto user) {
        log.info("updateUser: login={}, email={}", user.getLogin(), user.getEmail());
        userService.updateUser(user);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/deleteUser/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        log.info("deleteUser: id={}", id);
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/createInviteToken/{id}")
    public ResponseEntity<?> createInviteToken(@PathVariable Long id) {
        log.info("createInviteToken: userId={}", id);
        String inviteToken = userService.generateInviteToken(id);
        return ResponseEntity.ok(Map.of("token", inviteToken));
    }

    @PostMapping("/registerPushToken")
    public ResponseEntity<Void> registerPushToken(@RequestBody RegisterPushTokenRequest request) {
        log.info("registerPushToken: userId={}, token={}", request.getUserId(), request.getFcmToken());
        userService.registerPushToken(request);
        return ResponseEntity.noContent().build();
    }
}
