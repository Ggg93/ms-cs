package ru.gl.ms_cs.mapper;

import org.springframework.stereotype.Component;
import ru.gl.ms_cs.dto.user.UserDto;
import ru.gl.ms_cs.entity.Role;
import ru.gl.ms_cs.entity.User;
import ru.gl.ms_cs.exception.RecordNotFoundException;
import ru.gl.ms_cs.repository.RoleRep;

@Component
public class UserMapper {
    private final RoleRep roleRep;

    public UserMapper(RoleRep roleRep) {
        this.roleRep = roleRep;
    }

    public UserDto toDto(User user, boolean includePassword) {
        String password = includePassword ? user.getPassword() : null;
        return new UserDto(
                user.getId(),
                user.getLogin(),
                user.getLongName(),
                user.getEmail(),
                password,
                user.isActive(),
                user.getRole().getName(),
                user.isPushAllowed(),
                user.isTelegramAllowed(),
                user.isEmailAllowed(),
                user.getTelegramAuthorized(),
                null,
                user.getTelegramChatId(),
                null,
                user.getPushTokenUpdatedAt()
        );
    }

    public User toEntity(UserDto user) {
        Role role = roleRep.findByName(user.getRoleName()).orElseThrow(() -> new RecordNotFoundException("Роль не найдена"));
        return new User(
                user.getId(),
                role,
                user.getLongName(),
                user.getLogin(),
                user.getPassword(),
                user.getEmail(),
                user.isActive(),
                user.isPushAllowed(),
                user.isTelegramAllowed(),
                user.isEmailAllowed(),
                user.getTelegramAuthorized(),
                "",
                null,
                null,
                null,
                null);
    }
}
