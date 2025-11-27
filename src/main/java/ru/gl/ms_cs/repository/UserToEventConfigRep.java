package ru.gl.ms_cs.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.gl.ms_cs.entity.UserToEventConfig;

import java.util.List;
import java.util.Optional;

public interface UserToEventConfigRep extends JpaRepository<UserToEventConfig, Long> {

    List<UserToEventConfig> findAllByUser_Id(Long userId);

    Optional<UserToEventConfig> findByUser_IdAndEventConfig_Id(Long userId, Long eventConfigId);
}
