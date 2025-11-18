package ru.gl.ms_cs.service;

import ru.gl.ms_cs.dto.report.*;

import java.util.List;

public interface ReportService {

    List<ReportDto> getAll();

    ReportDto get(Long id);

    Long create(ReportDto reportDto);

    void update(ReportDto reportDto);

    void delete(Long id);

    List<ReportTypeDto> getReportTypes();

    List<ReportPeriodDto> getReportPeriods();

    List<ReportFrequencyDto> getReportFrequencies();

    ReportFileDto printReport(Long reportId);
}
