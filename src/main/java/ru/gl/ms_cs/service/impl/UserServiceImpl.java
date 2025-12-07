package ru.gl.ms_cs.service.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.gl.ms_cs.dto.user.RegisterPushTokenRequest;
import ru.gl.ms_cs.dto.user.UserDto;
import ru.gl.ms_cs.entity.Role;
import ru.gl.ms_cs.entity.User;
import ru.gl.ms_cs.enums.CommunicationChannelType;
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
import ru.gl.ms_cs.service.UserToEventConfigService;
import ru.gl.ms_cs.util.PasswordUtil;
import ru.gl.ms_cs.util.StringUtils;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private static final Logger log = LoggerFactory.getLogger(UserServiceImpl.class);
    private final SecurityService securityService;
    private final UserRep userRep;
    private final UserMapper userMapper;
    private final RoleRep roleRep;
    private final UserToEventConfigService userToEventConfigService;
    private final ServerLogServiceImpl serverLogService;

    @Autowired
    public UserServiceImpl(SecurityService securityService,
                           UserRep userRep,
                           UserMapper userMapper,
                           RoleRep roleRep,
                           UserToEventConfigService userToEventConfigService,
                           ServerLogServiceImpl serverLogService) {
        this.securityService = securityService;
        this.userRep = userRep;
        this.userMapper = userMapper;
        this.roleRep = roleRep;
        this.userToEventConfigService = userToEventConfigService;
        this.serverLogService = serverLogService;
    }

    @Transactional(readOnly = true)
    @Override
    public List<UserDto> getUsers() {
//        securityService.ensureAdmin();

        return userRep.findAll()
                .stream()
                .sorted(Comparator.comparing(User::getId))
                .map(u -> userMapper.toDto(u, false))
                .toList();
    }

    @Transactional
    @Override
    public UserDto getUser(Long id) {
//        securityService.ensureAdmin();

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
        user.setTelegramToken(StringUtils.generateNumbericString(6));
        user.setTelegramAuthorized(false);
        user = userRep.save(user);
        serverLogService.logCreation(user);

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

        User user = userRep.findById(userDto.getId()).orElseThrow(() -> new RecordNotFoundException("Пользователь не найден"));
        User userBeforeChanges = new User(user);
        Role role = roleRep.findByName(userDto.getRoleName()).orElseThrow(() -> new RecordNotFoundException("Роль не найдена"));

        user.setActive(userDto.isActive());
        user.setEmail(userDto.getEmail());
        user.setLogin(userDto.getLogin());
        user.setLongName(userDto.getLongName());
        user.setRole(role);
        if (!StringUtils.isNullOrEmpty(userDto.getPassword())) {
            user.setPassword(PasswordUtil.encode(userDto.getPassword()));
        }
        user.setPushAllowed(userDto.isPushAllowed());
        user.setTelegramAllowed(userDto.isTelegramAllowed());
        user.setEmailAllowed(userDto.isEmailAllowed());

        // можно снять флаг авторизации в телеграмме
        if (user.getTelegramAuthorized() && !userDto.getTelegramAuthorized()) {
            user.setTelegramAuthorized(userDto.getTelegramAuthorized());
        }

        userRep.save(user);
        serverLogService.logUpdate(userBeforeChanges, user);

        // отменяем привязки по каждому отмененному каналу, если были
        deleteCancelledBindings(userBeforeChanges, user);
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
        serverLogService.logDeletion(user);
    }

    @Override
    public List<CommunicationChannelType> getAllowedChannels(User u) {

        List<CommunicationChannelType> allowedChannels = new ArrayList<>();

        if (u.isPushAllowed()) allowedChannels.add(CommunicationChannelType.PUSH);
        if (u.isTelegramAllowed()) allowedChannels.add(CommunicationChannelType.TELEGRAM);
        if (u.isEmailAllowed()) allowedChannels.add(CommunicationChannelType.EMAIL);

        return allowedChannels;
    }

    @Override
    @Transactional
    public String generateInviteToken(Long id) {
        securityService.ensureAdmin();

        User user = userRep.findById(id).orElseThrow(() -> new RecordNotFoundException("Пользователь не найден"));
        User userBeforeChanges = new User(user);

        String inviteToken = StringUtils.generateNumbericString(6);
        user.setTelegramToken(inviteToken);
        user.setTelegramTokenExpiresAt(LocalDateTime.now().plusMinutes(10));

        userRep.save(user);
        serverLogService.logUpdate(userBeforeChanges, user);

        return inviteToken;
    }

    @Transactional
    @Override
    public UserDto findByTelegramChatId(Long chatId) {

        if (chatId == null || chatId == 0L) throw new RuntimeException("Неверный chatId");

        User user = userRep
                .findByTelegramChatId(chatId)
                .orElse(null);

        return user == null
                ? null
                : userMapper.toDto(user, false);
    }

    @Transactional
    @Override
    public boolean checkInvitationToken(Long chatId, String login, String token) {
        User user = userRep
                .findByLogin(login)
                .orElseThrow(() -> new RecordNotFoundException("Пользователь не найден"));

        String tokenInDb = user.getTelegramToken();
        boolean isAuthorized = tokenInDb != null && tokenInDb.equals(token);
        if (isAuthorized) {
            User userBeforeChanges = new User(user);
            user.setTelegramAuthorized(true);
            user.setTelegramChatId(chatId);

            userRep.save(user);
            serverLogService.logUpdate(userBeforeChanges, user);
        }

        log.info("Авторизация пользователя {}: {}",
                login,
                isAuthorized ? "выполнена успешно" : "неудачна");
        return isAuthorized;
    }

    @Transactional
    @Override
    public void registerPushToken(RegisterPushTokenRequest request) {
        if (request.getUserId() == null || request.getFcmToken() == null) {
            throw new BadRequestException("Ошибка: некорректный формат запроса");
        }

        User user = userRep
                .findById(request.getUserId())
                .orElseThrow(() -> new RecordNotFoundException("Пользователь не найден"));

        User userBeforeChanges = new User(user);

        user.setPushToken(request.getFcmToken());
        user.setPushTokenUpdatedAt(LocalDateTime.now());

        userRep.save(user);
        serverLogService.logUpdate(userBeforeChanges, user);
        log.info("Для пользователя N{} успешно присвоен новый FCM-токен", request.getUserId());
    }

    private void validateUser(UserDto user) {
        if (user == null || StringUtils.isNullOrEmpty(user.getLogin()) || StringUtils.isNullOrEmpty(user.getEmail())) {
            throw new BadRequestException("Необходимо указать логин и почту");
        }
    }

    private void deleteCancelledBindings(User userBeforeChanges, User user) {
        // отменяем пуши
        if (userBeforeChanges.isPushAllowed() && !user.isPushAllowed()) {
            userToEventConfigService.cancelCommuncationChannel(user.getId(), CommunicationChannelType.PUSH);
        }

        // отменяем телеграм-бота
        if (userBeforeChanges.isTelegramAllowed() && !user.isTelegramAllowed()) {
            userToEventConfigService.cancelCommuncationChannel(user.getId(), CommunicationChannelType.TELEGRAM);
        }

        // отменяем емаилы
        if (userBeforeChanges.isEmailAllowed() && !user.isEmailAllowed()) {
            userToEventConfigService.cancelCommuncationChannel(user.getId(), CommunicationChannelType.EMAIL);
        }
    }
}
