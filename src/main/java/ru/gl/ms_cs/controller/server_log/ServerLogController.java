package ru.gl.ms_cs.controller.server_log;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.gl.ms_cs.dto.server_log.ServerLogDto;
import ru.gl.ms_cs.service.ServerLogService;

import java.util.List;

@RestController
@RequestMapping("/api/log")
public class ServerLogController {

    private static final Logger log = LoggerFactory.getLogger(ServerLogController.class);
    private final ServerLogService serverLogService;

    @Autowired
    public ServerLogController(ServerLogService serverLogService) {
        this.serverLogService = serverLogService;
    }

    @GetMapping("/getLogs")
    public ResponseEntity<?> getLogs() {
        log.info("getLogs");
        List<ServerLogDto> logs = serverLogService.getLogs();
        return ResponseEntity.ok(logs);
    }
}
