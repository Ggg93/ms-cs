package ru.gl.ms_cs.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import ru.gl.ms_cs.dto.auth.AuthInfo;
import ru.gl.ms_cs.entity.Session;

import java.util.Optional;

public interface SessionRep extends JpaRepository<Session, Long> {

    Optional<Session> findByUuid(String uuid);

    @Query("""
            SELECT new ru.gl.ms_cs.dto.auth.AuthInfo(u.id, srv.id, r.name)
            FROM Session s
            LEFT JOIN s.user u
            LEFT JOIN u.role r
            LEFT JOIN s.server srv
            WHERE s.uuid = :uuid
            """)
    Optional<AuthInfo> findAuthInfoByUuid(String uuid);
}
