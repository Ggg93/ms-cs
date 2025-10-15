package ru.gl.ms_cs.enums;

import ru.gl.ms_cs.entity.Role;

import java.util.Optional;

public enum RoleType {
    ADMIN("Администратор"),
    SUPPORT("Техподдержка"),
    USER("Пользователь");

    private final String description;

    RoleType(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
