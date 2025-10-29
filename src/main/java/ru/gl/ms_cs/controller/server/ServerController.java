package ru.gl.ms_cs.controller.server;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.gl.ms_cs.dto.server.ServerDto;
import ru.gl.ms_cs.service.ServerService;

import java.util.List;

@RestController
@RequestMapping("/api/server")
public class ServerController {

    private static final Logger log = LoggerFactory.getLogger(ServerController.class);
    private final ServerService serverService;

    @Autowired
    public ServerController(ServerService serverService) {
        this.serverService = serverService;
    }

    @GetMapping("/getServers")
    public ResponseEntity<?> getServers() {
        log.info("getServers");
        List<ServerDto> servers = serverService.getServers();
        return ResponseEntity.ok(servers);
    }

    @GetMapping("/getServer/{id}")
    public ResponseEntity<?> getServer(@PathVariable Long id) {
        log.info("getServer: id={}", id);
        ServerDto server = serverService.getServer(id);
        return ResponseEntity.ok(server);
    }

    @PostMapping("/createServer")
    public ResponseEntity<?> createServer(@RequestBody ServerDto server) {
        log.info("createServer: name={}, ip={}, port={}", server.getName(), server.getIp(), server.getPort());
        Long id = serverService.createServer(server);
        return ResponseEntity.ok(id);
    }

    @PutMapping("/updateServer")
    public ResponseEntity<?> updateServer(@RequestBody ServerDto server) {
        log.info("updateServer: name={}, ip={}, port={}", server.getName(), server.getIp(), server.getPort());
        serverService.updateServer(server);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/deleteServer/{id}")
    public ResponseEntity<?> deleteServer(@PathVariable Long id) {
        log.info("deleteServer: id={}", id);
        serverService.deleteServer(id);
        return ResponseEntity.noContent().build();
    }
}
