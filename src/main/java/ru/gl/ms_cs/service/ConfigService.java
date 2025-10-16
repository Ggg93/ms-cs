package ru.gl.ms_cs.service;

public interface ConfigService {

    Integer getIntValue(String key);

    String getStringValue(String key);

    Boolean getBooleanValue(String key);
}
