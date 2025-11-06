package ru.gl.ms_cs.controller.agent;

import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.gl.ms_cs.dto.agent.AgentEventResponseDto;
import ru.gl.ms_cs.dto.auth.LoginResponseDto;
import ru.gl.ms_cs.dto.event.EventDto;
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

    @PostMapping("/receiveEvent")
    public ResponseEntity<AgentEventResponseDto> receiveEvent(HttpServletRequest request, @RequestBody EventDto eventDto) {
        log.info("receiveEvent: eventType={}", eventDto.getType().getName());
        AgentEventResponseDto responseDto = agentService.receiveEventFromAgent(request, eventDto);
        return ResponseEntity.ok(responseDto);
    }
}
