package ru.gl.ms_cs.service;

import ru.gl.ms_cs.dto.user.RegisterPushTokenRequest;
import ru.gl.ms_cs.dto.user.UserDto;
import ru.gl.ms_cs.entity.User;
import ru.gl.ms_cs.enums.CommunicationChannelType;

import java.util.List;

public interface UserService {

    List<UserDto> getUsers();

    UserDto getUser(Long id);

    Long createUser(UserDto user);

    void updateUser(UserDto user);

    void deleteUser(Long userId);

    List<CommunicationChannelType> getAllowedChannels(User u);

    String generateInviteToken(Long id);

    UserDto findByTelegramChatId(Long chatId);

    boolean checkInvitationToken(Long chatId, String login, String token);

    void registerPushToken(RegisterPushTokenRequest request);
}
