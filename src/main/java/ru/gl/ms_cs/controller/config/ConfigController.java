package ru.gl.ms_cs.controller.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.gl.ms_cs.dto.config.ConfigDto;
import ru.gl.ms_cs.service.ConfigService;

import java.util.List;

@RestController
@RequestMapping("/api/config")
public class ConfigController {

    private static final Logger log = LoggerFactory.getLogger(ConfigController.class);
    private final ConfigService configService;

    @Autowired
    public ConfigController(ConfigService configService) {
        this.configService = configService;
    }

    @GetMapping("/getConfig/{id}")
    public ResponseEntity<?> getConfig(@PathVariable Long id) {
        log.info("getConfig: id={}", id);
        ConfigDto config = configService.getConfig(id);
        return ResponseEntity.ok(config);
    }

    @GetMapping("/getConfigs")
    public ResponseEntity<?> getConfig() {
        log.info("getConfigs");
        List<ConfigDto> configs = configService.getConfigs();
        return ResponseEntity.ok(configs);
    }

    @PutMapping("/update")
    public ResponseEntity<?> update(@RequestBody ConfigDto configDto) {
        log.info("update: key={}, value={}", configDto.getKey(), configDto.getValue());
        configService.update(configDto);
        return ResponseEntity.noContent().build();
    }
}
