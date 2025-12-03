package ru.gl.ms_cs.service;

import ru.gl.ms_cs.dto.user.UserToEventConfigDto;
import ru.gl.ms_cs.dto.user.UserToEventConfigFlagsBoxDto;
import ru.gl.ms_cs.entity.User;
import ru.gl.ms_cs.enums.CommunicationChannelType;

import java.util.List;
import java.util.Set;

public interface UserToEventConfigService {

    List<UserToEventConfigDto> getAll();

    void updateFlags(List<UserToEventConfigFlagsBoxDto> flagsBoxes);

    List<UserToEventConfigDto> getByUser(Long userId);

    void cancelCommuncationChannel(Long userId, CommunicationChannelType communicationChannelType);

    List<User> findRecipientsByEventConfigId(Long eventConfigId);

    Set<CommunicationChannelType> getAllowedByUserChannelsByEvent(Long eventId, Long userId);
}
