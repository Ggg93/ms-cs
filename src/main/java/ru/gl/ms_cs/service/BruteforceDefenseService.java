package ru.gl.ms_cs.service;

public interface BruteforceDefenseService {

    boolean isBlocked(String ip);

    void registerFailedAttempt(String ip);

    void registerSuccessAttempt(String ip);
}
