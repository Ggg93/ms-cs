package ru.gl.ms_cs.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.gl.ms_cs.entity.BlockedIp;

import java.util.Optional;

public interface BlockedIpRep extends JpaRepository<BlockedIp, Long> {

    Optional<BlockedIp> findByIp(String ip);
}
