package ru.gl.ms_cs.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.gl.ms_cs.entity.Server;

import java.util.Optional;

public interface ServerRep extends JpaRepository<Server, Long> {

    boolean existsByIpAndPort(String ip, String port);

    Optional<Server> findByIp(String ip);

    boolean existsByIpAndPortAndIdNot(String ip, String port, Long id);
}
