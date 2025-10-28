package ru.gl.ms_cs.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.gl.ms_cs.dto.user.UserDto;
import ru.gl.ms_cs.entity.Role;
import ru.gl.ms_cs.entity.User;
import ru.gl.ms_cs.enums.RoleType;
import ru.gl.ms_cs.exception.BadRequestException;
import ru.gl.ms_cs.exception.ConflictException;
import ru.gl.ms_cs.exception.ForbiddenException;
import ru.gl.ms_cs.exception.RecordNotFoundException;
import ru.gl.ms_cs.mapper.UserMapper;
import ru.gl.ms_cs.repository.RoleRep;
import ru.gl.ms_cs.repository.UserRep;
import ru.gl.ms_cs.service.SecurityService;
import ru.gl.ms_cs.service.UserService;
import ru.gl.ms_cs.util.PasswordUtil;
import ru.gl.ms_cs.util.StringUtils;

import java.util.Comparator;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private final SecurityService securityService;
    private final UserRep userRep;
    private final UserMapper userMapper;
    private final RoleRep roleRep;

    @Autowired
    public UserServiceImpl(SecurityService securityService, UserRep userRep, UserMapper userMapper, RoleRep roleRep) {
        this.securityService = securityService;
        this.userRep = userRep;
        this.userMapper = userMapper;
        this.roleRep = roleRep;
    }

    @Transactional(readOnly = true)
    @Override
    public List<UserDto> getUsers() {
        securityService.ensureAdmin();
        return userRep.findAll()
                .stream()
                .sorted(Comparator.comparing(User::getId))
                .map(u -> userMapper.toDto(u, false))
                .toList();
    }

    @Override
    public UserDto getUser(Long id) {
        securityService.ensureAdmin();

        User user = userRep.findById(id).orElseThrow(() -> new RecordNotFoundException("Пользователь не найден"));
        return userMapper.toDto(user, false);
    }

    @Transactional
    @Override
    public Long createUser(UserDto userDto) {
        securityService.ensureAdmin();
        validateUser(userDto);

        if (userRep.existsByLogin(userDto.getLogin())) {
            throw new ConflictException("Пользователь с таким логином уже существует");
        }

        if (userRep.existsByEmail(userDto.getEmail())) {
            throw new ConflictException("Пользователь с такой почтой уже существует");
        }

        User user = userMapper.toEntity(userDto);
        user.setPassword(PasswordUtil.encode(userDto.getPassword()));
        user = userRep.save(user);

        return user.getId();
    }

    @Transactional
    @Override
    public void updateUser(UserDto userDto) {
        securityService.ensureAdmin();
        validateUser(userDto);

        if (userRep.existsByLoginAndIdNot(userDto.getLogin(), userDto.getId())) {
            throw new ConflictException("Пользователь с таким логином уже существует");
        }

        if (userRep.existsByEmailAndIdNot(userDto.getEmail(), userDto.getId())) {
            throw new ConflictException("Пользователь с такой почтой уже существует");
        }

        User userBeforeChanges = userRep.findById(userDto.getId()).orElseThrow(() -> new RecordNotFoundException("Пользователь не найден"));
        Role role = roleRep.findByName(userDto.getRoleName()).orElseThrow(() -> new RecordNotFoundException("Роль не найдена"));

        userBeforeChanges.setActive(userDto.isActive());
        userBeforeChanges.setEmail(userDto.getEmail());
        userBeforeChanges.setLogin(userDto.getLogin());
        userBeforeChanges.setLongName(userDto.getLongName());
        userBeforeChanges.setRole(role);
        if (!StringUtils.isNullOrEmpty(userDto.getPassword())) {
            userBeforeChanges.setPassword(PasswordUtil.encode(userDto.getPassword()));
        }

        userRep.save(userBeforeChanges);
    }

    @Transactional
    @Override
    public void deleteUser(Long userId) {
        securityService.ensureAdmin();

        User user = userRep.findById(userId).orElseThrow(() -> new RecordNotFoundException("Пользователь не найден"));
        if (user.getRole().getName().equals(RoleType.ADMIN.name())) {
            throw new ForbiddenException("Нельзя удалить администратора");
        }

        userRep.delete(user);
    }

    private void validateUser(UserDto user) {
        if (user == null || StringUtils.isNullOrEmpty(user.getLogin()) || StringUtils.isNullOrEmpty(user.getEmail())) {
            throw new BadRequestException("Необходимо указать логин и почту");
        }
    }
}
