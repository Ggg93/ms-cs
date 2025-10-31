package ru.gl.ms_cs.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.gl.ms_cs.entity.Report;

public interface ReportRep extends JpaRepository<Report, Long> {
}
