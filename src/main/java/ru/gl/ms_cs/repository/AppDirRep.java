package ru.gl.ms_cs.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.gl.ms_cs.entity.AppDir;

import java.util.List;

public interface AppDirRep extends JpaRepository<AppDir, Long> {

    List<AppDir> findAllByAppId(Long appId);

    boolean existsByAppIdAndDirectory(Long appId, String directory);
}
