package ru.gl.ms_cs;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.SpringBootVersion;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.core.SpringVersion;
import org.springframework.scheduling.annotation.EnableScheduling;
import ru.gl.ms_cs.controller.auth.AuthController;

@SpringBootApplication
@EnableScheduling
public class MsCsApplication {
    private static final Logger log = LoggerFactory.getLogger(MsCsApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(MsCsApplication.class, args);
        log.info("Spring Framework version: " + SpringVersion.getVersion());
        log.info("Spring Boot version: " + SpringBootVersion.getVersion());
        log.info("App started!");
    }

}
