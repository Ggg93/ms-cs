package ru.gl.ms_cs.controller.admin;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.gl.ms_cs.dto.admin.AgentState;
import ru.gl.ms_cs.service.AdminService;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private static final Logger log = LoggerFactory.getLogger(AdminController.class);
    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @GetMapping("/getStateOfAgents")
    public ResponseEntity<List<AgentState>> getStateOfAgents() {
        log.info("getStateOfAgents");
        List<AgentState> agentStates = adminService.getStateOfAgents();
        return ResponseEntity.ok(agentStates);
    }
}
