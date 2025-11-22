package ru.gl.ms_cs.report;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import ru.gl.ms_cs.dto.report.ReportFileDto;
import ru.gl.ms_cs.entity.Report;
import ru.gl.ms_cs.enums.OperationType;
import ru.gl.ms_cs.enums.ReportType;
import ru.gl.ms_cs.service.OperationService;
import ru.gl.ms_cs.service.report.builder.ReportBuilder;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class ReportUtils {

    private static final Logger log = LoggerFactory.getLogger(ReportUtils.class);
    private final Map<ReportType, ReportBuilder> builders = new HashMap<>();
    private final OperationService operationService;

    public ReportUtils(List<ReportBuilder> builders, OperationService operationService) {
        this.operationService = operationService;

        for (ReportBuilder builder : builders) {
            this.builders.put(builder.getType(), builder);
        }
    }

    public ReportFileDto makeReport(Report report) {
        ReportBuilder builder = builders.get(report.getType());
        if (builder == null) {
            log.warn("Отсутствует обработчик для отчета {}", report.getType().getDescription());
            throw new UnsupportedOperationException("Отчет не может быть распечатан");
        }
        ReportFileDto file = builder.build(report, calcFrom(report), calcTo(report));

        operationService.createOperation(OperationType.REPORT, report.getId(), "Отчет успешно распечатан");
        return file;
    }

    public static boolean isTimeToRun(Report report) {
        // не предусмотрено ни одного канала отправки
        if (!report.isSaveOnDisk() && !report.isSendViaEmail()) return false;

        LocalDate today = LocalDate.now();

        // дата формирования не задана или ещё не наступила
        if (report.getNextTime() == null || report.getNextTime().toLocalDate().isAfter(today)) return false;

        return true;
    }

    public static LocalDate calcFrom(Report report) {
        LocalDate dateFrom = LocalDate.now();
        switch (report.getPeriod()) {
            case TODAY -> {
                return dateFrom;
            }
            case LAST_DAY -> dateFrom = dateFrom.minusDays(1);
            case LAST_WEEK -> dateFrom = dateFrom.minusWeeks(1);
            case LAST_MONTH -> dateFrom = dateFrom.minusMonths(1);
        }
        return dateFrom;
    }

    public static LocalDate calcTo(Report report) {
        LocalDate endDate = LocalDate.now();
        switch (report.getPeriod()) {
            case TODAY -> endDate = endDate.plusDays(1);
        }
        return endDate;
    }

    public static LocalDateTime calcNextTime(Report report) {
        LocalDate today = LocalDate.now();
        LocalDate nextTime = null;

        switch (report.getFrequency()) {
            case SINGLE -> nextTime = null;
            case DAILY -> nextTime = today.plusDays(1);
            case WEEKLY -> nextTime = today.plusWeeks(1);
            case MONTHLY -> nextTime = today.plusMonths(1);
        }

        return nextTime != null ? nextTime.atStartOfDay() : null;
    }
}
