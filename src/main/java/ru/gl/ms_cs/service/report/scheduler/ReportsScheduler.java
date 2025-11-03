package ru.gl.ms_cs.service.report.scheduler;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import ru.gl.ms_cs.service.report.ReportBuilderService;

import java.util.concurrent.TimeUnit;

@Component
public class ReportsScheduler {

    private final ReportBuilderService reportService;

    public ReportsScheduler(ReportBuilderService reportService) {
        this.reportService = reportService;
    }

    @Scheduled(fixedDelay = 5, timeUnit = TimeUnit.MINUTES)
    public void run() {
        reportService.processReports();
    }
}
