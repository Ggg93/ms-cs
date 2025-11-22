package ru.gl.ms_cs.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
public class TestModeException extends RuntimeException {

    public TestModeException(String message) {
        super(message);
    }
}
