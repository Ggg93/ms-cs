package ru.gl.ms_cs.controller.test;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.gl.ms_cs.exception.RecordNotFoundException;
import ru.gl.ms_cs.service.TestService;

import javax.security.sasl.AuthenticationException;


@RestController
@RequestMapping("/api/test")
public class TestController {

    private static final Logger log = LoggerFactory.getLogger(TestController.class);
    private final TestService testService;

    public TestController(TestService testService) {
        this.testService = testService;
    }

    @GetMapping("/health")
    public ResponseEntity<Void> health(@RequestHeader(value = "Authorization", required = false) String authHeader) {
        log.info("health");

        try {
            boolean isDbOk = testService.health(authHeader);
            return ResponseEntity
                    .status(isDbOk
                            ? HttpStatus.OK
                            : HttpStatus.INTERNAL_SERVER_ERROR)
                    .build();
        } catch (AuthenticationException ex) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        } catch (IllegalStateException ex) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        } catch (RecordNotFoundException ex) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @GetMapping("/testConnection")
    public ResponseEntity<Void> testConnection(@RequestHeader(value = "Authorization", required = false) String authHeader) {
        log.info("testConnection");

        try {
            boolean isConOk = testService.testConnection(authHeader);
            if (isConOk) {
                return ResponseEntity.noContent().build();
            } else {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
            }
        } catch (AuthenticationException ex) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        } catch (IllegalStateException ex) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        } catch (RecordNotFoundException ex) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }


    }
}
