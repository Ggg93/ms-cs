package ru.gl.ms_cs.report;

import ru.gl.ms_cs.entity.Report;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class ReportUtils {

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
