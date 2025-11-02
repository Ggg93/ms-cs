package ru.gl.ms_cs.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.gl.ms_cs.entity.ReportUser;

import java.util.List;
import java.util.Optional;

public interface ReportUserRep extends JpaRepository<ReportUser, Long> {

    List<ReportUser> findAllByReport_Id(Long reportId);
    Optional<ReportUser> findByReport_IdAndUser_Id(Long reportId, Long userId);
}
