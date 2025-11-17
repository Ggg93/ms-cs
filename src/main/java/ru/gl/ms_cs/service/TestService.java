package ru.gl.ms_cs.service;


import javax.security.sasl.AuthenticationException;

public interface TestService {

    boolean health(String authHeader) throws AuthenticationException;

    boolean testConnection(String authHeader) throws AuthenticationException;
}
