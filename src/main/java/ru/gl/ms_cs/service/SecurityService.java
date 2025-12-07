package ru.gl.ms_cs.service;

import ru.gl.ms_cs.entity.User;

public interface SecurityService {

    public User getCurrentUser();

    public void ensureAdmin();

    public void ensureSupport();
}
