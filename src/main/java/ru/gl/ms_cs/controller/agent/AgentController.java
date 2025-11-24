package ru.gl.ms_cs.controller.agent;

import jakarta.servlet.http.HttpServletRequest;
import org.apache.coyote.BadRequestException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import ru.gl.ms_cs.dto.agent.AgentGetConfigurationResponseDto;
import ru.gl.ms_cs.dto.agent.AgentStatusResponseDto;
import ru.gl.ms_cs.dto.agent.GetConfigurationRequestDto;
import ru.gl.ms_cs.dto.auth.LoginResponseDto;
import ru.gl.ms_cs.dto.event.EventDto;
import ru.gl.ms_cs.dto.task.TaskDto;
import ru.gl.ms_cs.service.AgentService;

@RestController
@RequestMapping("/api/agent")
public class AgentController {

    private static final Logger log = LoggerFactory.getLogger(AgentController.class);
    private final AgentService agentService;

    public AgentController(AgentService agentService) {
        this.agentService = agentService;
    }

    @GetMapping("/checkConnection")
    public ResponseEntity<Void> checkConnection() {
        log.info("checkConnection");
        agentService.checkConnection();
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/auth")
    public ResponseEntity<LoginResponseDto> auth(HttpServletRequest request) {
        log.info("auth from {}", request.getRemoteAddr());
        LoginResponseDto responseDto = agentService.auth(request);
        return ResponseEntity.ok(responseDto);
    }

    @PostMapping("/getConfiguration")
    public ResponseEntity<AgentGetConfigurationResponseDto> auth(@RequestBody GetConfigurationRequestDto requestDto) {
        log.info("getConfiguration: serverId={}", requestDto.getServerId());
        AgentGetConfigurationResponseDto resp = agentService.getConfiguration(requestDto.getServerId());
        return ResponseEntity.ok(resp);
    }

    @PostMapping("/receiveEvent")
    public ResponseEntity<AgentStatusResponseDto> receiveEvent(@RequestBody EventDto event) {
        log.info("receiveEvent: eventType={}", event.getType().getName());
        AgentStatusResponseDto responseDto = agentService.receiveEventFromAgent(event);
        return ResponseEntity.ok(responseDto);
    }

    @PatchMapping("/updateTaskStatus")
    public ResponseEntity<AgentStatusResponseDto> updateTaskStatus(@RequestBody TaskDto task) {
        log.info("updateTaskStatus: taskId={}, status={}", task.getId(), task.getStatus().getName());

        AgentStatusResponseDto responseDto = null;
        try {
            responseDto = agentService.updateTaskStatus(task);
        } catch (BadRequestException e) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(responseDto);
    }

    @PostMapping("/uploadLogs")
    public ResponseEntity<?> uploadLogs(
            @RequestParam("taskId") Long taskId,
            @RequestPart("file") MultipartFile file) {
        log.info("uploadLogs: taskId={}, size={}", taskId, file.getSize());

        try {
            agentService.saveTaskLogs(taskId, file);
            return ResponseEntity.ok().build();

        } catch (Exception e) {
            log.error("Ошибка в uploadLogs: ", e);
            return ResponseEntity.internalServerError().body("Ошибка: " + e.getMessage());
        }
    }
}
