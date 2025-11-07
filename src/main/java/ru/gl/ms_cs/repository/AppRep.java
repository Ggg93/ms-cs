package ru.gl.ms_cs.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.gl.ms_cs.entity.App;

public interface AppRep extends JpaRepository<App, Long> {
}
