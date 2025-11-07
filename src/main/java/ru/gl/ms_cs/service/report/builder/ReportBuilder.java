package ru.gl.ms_cs.service.report.builder;

import ru.gl.ms_cs.dto.report.ReportFileDto;
import ru.gl.ms_cs.entity.Report;
import ru.gl.ms_cs.enums.ReportType;

import java.time.LocalDate;

public interface ReportBuilder {

    ReportType getType();

    ReportFileDto build(Report report, LocalDate from, LocalDate to);
}
