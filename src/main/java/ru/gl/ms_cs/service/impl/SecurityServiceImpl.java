package ru.gl.ms_cs.service.impl;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import ru.gl.ms_cs.entity.User;
import ru.gl.ms_cs.enums.RoleType;
import ru.gl.ms_cs.exception.ForbiddenException;
import ru.gl.ms_cs.repository.SessionRep;
import ru.gl.ms_cs.service.SecurityService;

@Service
public class SecurityServiceImpl implements SecurityService {

    private final SessionRep sessionRep;

    public SecurityServiceImpl(SessionRep sessionRep) {
        this.sessionRep = sessionRep;
    }

    @Override
    public User getCurrentUser() {
        HttpServletRequest request = ((ServletRequestAttributes)
                RequestContextHolder.getRequestAttributes()).getRequest();
        String authHeader = request.getHeader("Authorization");
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            throw new AccessDeniedException("Некорректный заголовок авторизации");
        }

        String token = authHeader.substring(7);
        return sessionRep.findByUuid(token)
                .orElseThrow(() -> new AccessDeniedException("Неизвестная сессия"))
                .getUser();
    }

    @Override
    public void ensureAdmin() {
        User user = getCurrentUser();
        if (!user.getRole().getName().equals(RoleType.ADMIN.name())) {
            throw new ForbiddenException("Доступ запрещен");
        }
    }

    @Override
    public void ensureSupport() {
        User user = getCurrentUser();
        String roleName = user.getRole().getName();
        if (!roleName.equals(RoleType.ADMIN.name()) &&
                !roleName.equals(RoleType.SUPPORT.name())) {
            throw new ForbiddenException("Доступ запрещен");
        }
    }
}
