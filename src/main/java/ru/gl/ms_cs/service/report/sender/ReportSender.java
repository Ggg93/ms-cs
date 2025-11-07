package ru.gl.ms_cs.service.report.sender;

import ru.gl.ms_cs.dto.report.ReportFileDto;
import ru.gl.ms_cs.entity.Report;

import java.io.IOException;

public interface ReportSender {

    void send(Report report, ReportFileDto reportFile) throws IOException;

    boolean supports(Report report);
}
