package ru.gl.ms_cs.service.report.builder;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import ru.gl.ms_cs.dto.report.ReportFileDto;
import ru.gl.ms_cs.entity.Event;
import ru.gl.ms_cs.entity.Report;
import ru.gl.ms_cs.enums.ReportType;
import ru.gl.ms_cs.repository.EventRep;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDate;
import java.util.List;

@Component
public class EventsReportBuilder implements ReportBuilder {

    private static final Logger log = LoggerFactory.getLogger(EventsReportBuilder.class);
    private final EventRep eventRep;

    public EventsReportBuilder(EventRep eventRep) {
        this.eventRep = eventRep;
    }

    @Override
    public ReportType getType() {
        return ReportType.EVENTS_REPORT;
    }

    @Override
    public ReportFileDto build(Report report, LocalDate from, LocalDate to) {
        ReportFileDto file = new ReportFileDto();

        try (InputStream is = getClass().getResourceAsStream("/reports/EventsReport.xlsx")) {
            Workbook wb = new XSSFWorkbook(is);
            Sheet sheet = wb.getSheetAt(0);

            List<Event> events = eventRep.findAllByCreatedBetween(
                    from.atStartOfDay(),
                    to.atStartOfDay().minusSeconds(1));

            int rowNum = 1;
            for (Event event : events) {
                Row row = sheet.createRow(rowNum++);
                row.createCell(0).setCellValue(event.getId());
                row.createCell(1).setCellValue(event.getServer().getName());
                row.createCell(2).setCellValue(event.getType().getDescription());
                row.createCell(3).setCellValue(event.getCreated());
            }

            String fileName = report.getName() + "_" + LocalDate.now() + ".xlsx";

            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            wb.write(baos);
            wb.close();

            file.setFileName(fileName);
            file.setFile(baos.toByteArray());
            log.info("Отчет {} сформирован. Название: {}", report.getType().name(), fileName);

        } catch (IOException ex) {
            log.error("Ошибка! Шаблон отчета {} не найден!", report.getType().name());
        }

        return file;
    }
}
