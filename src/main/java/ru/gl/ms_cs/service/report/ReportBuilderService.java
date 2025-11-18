package ru.gl.ms_cs.service.report;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import ru.gl.ms_cs.dto.report.ReportFileDto;
import ru.gl.ms_cs.entity.Report;
import ru.gl.ms_cs.enums.ReportFrequency;
import ru.gl.ms_cs.enums.ReportType;
import ru.gl.ms_cs.report.ReportUtils;
import ru.gl.ms_cs.repository.ReportRep;
import ru.gl.ms_cs.service.ServerLogService;
import ru.gl.ms_cs.service.report.builder.ReportBuilder;
import ru.gl.ms_cs.service.report.sender.ReportSender;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static ru.gl.ms_cs.report.ReportUtils.*;

@Service
public class ReportBuilderService {

    private static final Logger log = LoggerFactory.getLogger(ReportBuilderService.class);
    private final ReportRep reportRep;
    private final List<ReportSender> senders;
    private final ServerLogService logService;
    private final ReportUtils reportUtils;

    public ReportBuilderService(ReportRep reportRep, List<ReportSender> senders, ServerLogService logService, ReportUtils reportUtils) {
        this.reportRep = reportRep;
        this.senders = senders;
        this.logService = logService;
        this.reportUtils = reportUtils;
    }

    public void processReports() {
        log.info("Запущен регулярный процесс генерации отчетов");
        List<Report> reports = reportRep.findAllByActiveTrue();

        for (Report report : reports) {
            if (isTimeToRun(report)) {
                try {
                    ReportFileDto file = reportUtils.makeReport(report);
                    senders.forEach(sender -> {
                        if (sender.supports(report)) {
                            try {
                                sender.send(report, file);
                            } catch (IOException e) {
                                log.error("Произошла ошибка при отправке отчета {}", report.getType(), e);
                            }
                        }
                    });

                    Report reportBeforeChanges = new Report(report);
                    report.setLastTimeCreated(LocalDateTime.now());
                    report.setNextTime(calcNextTime(report));

                    if (report.getFrequency() == ReportFrequency.SINGLE) {
                        report.setActive(false);
                    }

                    reportRep.save(report);
                    logService.logUpdate(reportBeforeChanges, report);
                    log.info("Отчет {} обновлен. Следующая дата запуска: {}", report.getName(), report.getNextTime());
                } catch (Exception e) {
                    log.error("Произошла ошибка", e);
                }
            }
        }
    }
}
