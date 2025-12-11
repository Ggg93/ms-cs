package ru.gl.ms_cs.service.report.builder;

import org.apache.poi.ss.usermodel.*;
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
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.List;

@Component
public class EventsReportBuilder implements ReportBuilder {

    private static final Logger log = LoggerFactory.getLogger(EventsReportBuilder.class);
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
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

            List<Event> events = eventRep.findAllByCreatedBetweenWithServerAndApp(
                    from.atStartOfDay(),
                    to.atStartOfDay().minusSeconds(1));

            CreationHelper helper = wb.getCreationHelper();
            CellStyle dateTimeCellStyle = wb.createCellStyle();
            dateTimeCellStyle.setDataFormat(
                    helper.createDataFormat().getFormat("yyyy-mm-dd hh:mm:ss"));

            int rowNum = 1;
            for (Event event : events) {
                Row row = sheet.createRow(rowNum++);
                row.createCell(0).setCellValue(event.getId());
                row.createCell(1).setCellValue(event.getServer() != null ? event.getServer().getName() : "-");
                row.createCell(2).setCellValue(event.getApp() != null ? event.getApp().getName() : "-");
                row.createCell(3).setCellValue(event.getType().getDescription());

                Instant inst = event.getCreated().atZone(ZoneId.systemDefault()).toInstant();
                Date date = Date.from(inst);
                Cell dateCell = row.createCell(4);
                dateCell.setCellValue(date);
                dateCell.setCellStyle(dateTimeCellStyle);
//                row.createCell(4).setCellValue(event.getCreated().format(FORMATTER));

                row.createCell(5).setCellValue(event.getNote());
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
