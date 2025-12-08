package ru.gl.ms_cs.service;

import ru.gl.ms_cs.dto.auth.LoginRequestDto;
import ru.gl.ms_cs.dto.auth.LoginResponseDto;

public interface AuthService {

    LoginResponseDto login(LoginRequestDto request, String ip);

    boolean checkSession(String sessionId);
}
