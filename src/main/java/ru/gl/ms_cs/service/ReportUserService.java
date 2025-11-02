package ru.gl.ms_cs.service;

import ru.gl.ms_cs.dto.report.ReportUserDto;

import java.util.List;

public interface ReportUserService {

    List<ReportUserDto> getUsersByReportId(Long reportId);

    Long create(ReportUserDto dto);

    void delete(ReportUserDto dto);
}
