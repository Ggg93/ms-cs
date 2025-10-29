package ru.gl.ms_cs.controller.session;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.gl.ms_cs.dto.session.SessionDto;
import ru.gl.ms_cs.service.SessionService;

import java.util.List;

@RestController
@RequestMapping("/api/session")
public class SessionController {

    private static final Logger log = LoggerFactory.getLogger(SessionController.class);
    private final SessionService sessionService;

    @Autowired
    public SessionController(SessionService sessionService) {
        this.sessionService = sessionService;
    }

    @GetMapping("/getSessions")
    public ResponseEntity<?> getSessions() {
        log.info("getSessions");
        List<SessionDto> sessions = sessionService.getSessions();
        return ResponseEntity.ok(sessions);
    }
}
