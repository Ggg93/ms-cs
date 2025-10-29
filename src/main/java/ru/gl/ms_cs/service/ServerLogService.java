package ru.gl.ms_cs.service;

public interface ServerLogService {

    void logCreation(Object entity);

    void logUpdate(Object oldEntity, Object newEntity);

    void logDeletion(Object entity);
}
