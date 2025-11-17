package ru.gl.ms_cs.enums;

public enum HttpMethod {
    GET,
    POST,
    PUT,
    PATCH,
    DELETE,
    HEAD,
    OPTIONS;

    @Override
    public String toString() {
        return this.name();
    }
}
