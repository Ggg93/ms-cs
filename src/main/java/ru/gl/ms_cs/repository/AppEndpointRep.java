package ru.gl.ms_cs.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.gl.ms_cs.entity.AppEndpoint;

import java.util.List;

public interface AppEndpointRep extends JpaRepository<AppEndpoint, Long> {

    List<AppEndpoint> findAllByAppId(Long appId);

    boolean existsByAppIdAndEndpointAndIdNot(Long appId, String endpoint, Long id);
}
