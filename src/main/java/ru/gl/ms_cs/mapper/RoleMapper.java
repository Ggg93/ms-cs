package ru.gl.ms_cs.mapper;

import org.springframework.stereotype.Component;
import ru.gl.ms_cs.dto.role.RoleDto;
import ru.gl.ms_cs.entity.Role;
import ru.gl.ms_cs.repository.RoleRep;

@Component
public class RoleMapper {

    private final RoleRep roleRep;

    public RoleMapper(RoleRep roleRep) {
        this.roleRep = roleRep;
    }

    public RoleDto toDto(Role role) {
        return new RoleDto(
                role.getId(),
                role.getName(),
                role.getDescription()
        );
    }
}
