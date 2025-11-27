package ru.gl.ms_cs.service;

import ru.gl.ms_cs.dto.user.UserToEventConfigDto;
import ru.gl.ms_cs.dto.user.UserToEventConfigFlagsBoxDto;

import java.util.List;

public interface UserToEventConfigService {

    List<UserToEventConfigDto> getAll();

    void updateFlags(List<UserToEventConfigFlagsBoxDto> flagsBoxes);

    List<UserToEventConfigDto> getByUser(Long userId);
}
