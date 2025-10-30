package ru.gl.ms_cs.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.gl.ms_cs.entity.Config;

import java.util.Optional;

public interface ConfigRep extends JpaRepository<Config, Long> {

    Optional<Config> findByKey(String key);

    boolean existsByKey(String key);
}
