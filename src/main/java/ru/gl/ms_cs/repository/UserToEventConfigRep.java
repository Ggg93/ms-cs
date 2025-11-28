package ru.gl.ms_cs.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ru.gl.ms_cs.entity.UserToEventConfig;

import java.util.List;
import java.util.Optional;

public interface UserToEventConfigRep extends JpaRepository<UserToEventConfig, Long> {

    List<UserToEventConfig> findAllByUser_Id(Long userId);

    Optional<UserToEventConfig> findByUser_IdAndEventConfig_Id(Long userId, Long eventConfigId);

    @Query("""
            SELECT u
            FROM UserToEventConfig u
            WHERE u.eventConfig.id = :eventConfigId
                AND (u.pushAllowed = true
                    OR u.telegramAllowed = true
                    OR u.emailAllowed = true)
            """)
    List<UserToEventConfig> findActiveBindingsByEventConfigId(@Param("eventConfigId") Long eventConfigId);
}
