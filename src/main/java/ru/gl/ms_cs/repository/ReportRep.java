package ru.gl.ms_cs.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.gl.ms_cs.entity.Report;

import java.util.List;

public interface ReportRep extends JpaRepository<Report, Long> {

    List<Report> findAllByActiveTrue();

}
