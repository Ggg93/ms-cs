package ru.gl.ms_cs.service;

import ru.gl.ms_cs.dto.user.UserDto;
import ru.gl.ms_cs.entity.User;

import java.util.List;
import java.util.Set;

public interface UserService {

    List<UserDto> getUsers();

    UserDto getUser(Long id);

    Long createUser(UserDto user);

    void updateUser(UserDto user);

    void deleteUser(Long userId);
}
