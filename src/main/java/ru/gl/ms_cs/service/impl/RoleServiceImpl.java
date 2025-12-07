package ru.gl.ms_cs.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.gl.ms_cs.dto.role.RoleDto;
import ru.gl.ms_cs.mapper.RoleMapper;
import ru.gl.ms_cs.repository.RoleRep;
import ru.gl.ms_cs.service.RoleService;
import ru.gl.ms_cs.service.SecurityService;

import java.util.List;

@Service
public class RoleServiceImpl implements RoleService {

    private final SecurityService securityService;
    private final RoleRep roleRep;
    private final RoleMapper roleMapper;

    public RoleServiceImpl(SecurityService securityService, RoleRep roleRep, RoleMapper roleMapper) {
        this.securityService = securityService;
        this.roleRep = roleRep;
        this.roleMapper = roleMapper;
    }

    @Transactional(readOnly = true)
    @Override
    public List<RoleDto> getRoles() {
//        securityService.ensureAdmin();

        return roleRep.findAll().stream()
                .map(roleMapper::toDto)
                .toList();
    }
}
