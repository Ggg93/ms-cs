package ru.gl.ms_cs.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.gl.ms_cs.entity.ReportUser;

import java.util.List;

public interface ReportUserRep extends JpaRepository<ReportUser, Long> {

    List<ReportUser> findAllByReport_Id(Long reportId);
}
