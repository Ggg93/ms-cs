package ru.gl.ms_cs.exception;

public class InvalidDatabaseStateException extends RuntimeException {

    public InvalidDatabaseStateException(String message) {
        super(message);
    }

    public InvalidDatabaseStateException(String message, Throwable cause) {
        super(message, cause);
    }
}
