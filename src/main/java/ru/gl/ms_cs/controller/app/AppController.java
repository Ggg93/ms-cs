package ru.gl.ms_cs.controller.app;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.gl.ms_cs.dto.app.AppDirDto;
import ru.gl.ms_cs.dto.app.AppDto;
import ru.gl.ms_cs.dto.app.AppEndpointDto;
import ru.gl.ms_cs.enums.HttpMethod;
import ru.gl.ms_cs.service.AppService;

import java.util.List;

@RestController
@RequestMapping("/api/app")
public class AppController {

    private static final Logger log = LoggerFactory.getLogger(AppController.class);
    private final AppService appService;

    public AppController(AppService appService) {
        this.appService = appService;
    }

    @GetMapping("/getAllAppsByServerId/{serverId}")
    public ResponseEntity<List<AppDto>> getAllAppsByServerId(@PathVariable Long serverId) {
        log.info("getAllAppsByServerId: serverId={}", serverId);
        List<AppDto> apps = appService.getAllAppsByServerId(serverId);
        return ResponseEntity.ok(apps);
    }

    @GetMapping("/getAppById/{appId}")
    public ResponseEntity<AppDto> getAppById(@PathVariable Long appId) {
        log.info("getAppById: appId={}", appId);
        AppDto app = appService.getAppById(appId);
        return ResponseEntity.ok(app);
    }

    @GetMapping("/getDirsByAppId/{appId}")
    public ResponseEntity<List<AppDirDto>> getDirsByAppId(@PathVariable Long appId) {
        log.info("getDirsByAppId: appId={}", appId);
        List<AppDirDto> app = appService.getDirsByAppId(appId);
        return ResponseEntity.ok(app);
    }

    @GetMapping("/getEndpointsByAppId/{appId}")
    public ResponseEntity<List<AppEndpointDto>> getEndpointsByAppId(@PathVariable Long appId) {
        log.info("getEndpointsByAppId: appId={}", appId);
        List<AppEndpointDto> app = appService.getEndpointsByAppId(appId);
        return ResponseEntity.ok(app);
    }

    @PostMapping("/createApp")
    public ResponseEntity<Long> createApp(@RequestBody AppDto app) {
        log.info("createApp");
        Long id = appService.createApp(app);
        return ResponseEntity.ok(id);
    }

    @PutMapping("/updateApp")
    public ResponseEntity<Void> updateApp(@RequestBody AppDto app) {
        log.info("updateApp");
        appService.updateApp(app);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/deleteApp/{id}")
    public ResponseEntity<Void> deleteApp(@PathVariable Long id) {
        log.info("deleteApp: id={}", id);
        appService.deleteApp(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/createAppDir")
    public ResponseEntity<Long> createAppDir(@RequestBody AppDirDto appDir) {
        log.info("createAppDir");
        Long id = appService.createAppDir(appDir);
        return ResponseEntity.ok(id);
    }

    @PutMapping("/updateAppDir")
    public ResponseEntity<Void> updateAppDir(@RequestBody AppDirDto appDir) {
        log.info("updateAppDir");
        appService.updateAppDir(appDir);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/deleteAppDir/{id}")
    public ResponseEntity<Void> deleteAppDir(@PathVariable Long id) {
        log.info("deleteAppDir: id={}", id);
        appService.deleteAppDir(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/createAppEndpoint")
    public ResponseEntity<Long> createAppEndpoint(@RequestBody AppEndpointDto appEndpoint) {
        log.info("createAppEndpoint");
        Long id = appService.createAppEndpoint(appEndpoint);
        return ResponseEntity.ok(id);
    }

    @PutMapping("/updateAppEndpoint")
    public ResponseEntity<Void> updateAppEndpoint(@RequestBody AppEndpointDto appEndpoint) {
        log.info("updateAppEndpoint: id={}", appEndpoint.getId());
        appService.updateAppEndpoint(appEndpoint);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/deleteAppEndpoint/{id}")
    public ResponseEntity<Void> deleteAppEndpoint(@PathVariable Long id) {
        log.info("deleteAppEndpoint: id={}", id);
        appService.deleteAppEndpoint(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/getHttpMethods")
    public ResponseEntity<List<HttpMethod>> getHttpMethods() {
        log.info("getHttpMethods");
        List<HttpMethod> methods = appService.getHttpMethods();
        return ResponseEntity.ok(methods);
    }
}
