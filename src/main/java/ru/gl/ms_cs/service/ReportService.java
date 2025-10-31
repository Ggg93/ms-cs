package ru.gl.ms_cs.service;

import ru.gl.ms_cs.dto.report.ReportDto;
import ru.gl.ms_cs.dto.report.ReportFrequencyDto;
import ru.gl.ms_cs.dto.report.ReportPeriodDto;
import ru.gl.ms_cs.dto.report.ReportTypeDto;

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
}
