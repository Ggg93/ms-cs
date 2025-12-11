package ru.gl.ms_cs.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.gl.ms_cs.entity.App;

import java.util.List;
import java.util.Optional;

public interface AppRep extends JpaRepository<App, Long> {

    List<App> findAllByServerId(Long serverId);
    Optional<App> findByCode(String appCode);
    Optional<App> findByHostContainingOrHostContaining(String host1, String host2);
    Optional<App> findByName(String name);
}
