package ru.gl.ms_cs.controller.report;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.gl.ms_cs.dto.report.*;
import ru.gl.ms_cs.service.ReportService;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;

@RestController
@RequestMapping("/api/report")
public class ReportController {

    private static final Logger log = LoggerFactory.getLogger(ReportController.class);
    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<ReportDto> get(@PathVariable Long id) {
        log.info("get: id={}", id);
        ReportDto report = reportService.get(id);
        return ResponseEntity.ok(report);
    }

    @GetMapping("/printReport/{reportId}")
    public ResponseEntity<?> printReport(@PathVariable Long reportId) {
        log.info("printReport: id={}", reportId);

        try {
            ReportFileDto report = reportService.printReport(reportId);

            ByteArrayResource resource = new ByteArrayResource(report.getFile());
            String encodedFileName = URLEncoder.encode(report.getFileName(), StandardCharsets.UTF_8).replace("+", "%20");
            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"report.xlsx\"; filename*=UTF-8''" + encodedFileName)
                    .contentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
                    .contentLength(report.getFile().length)
                    .body(resource);
        } catch (UnsupportedOperationException ex) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Ошибка формирования отчета: " + ex.getMessage());
        }
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<ReportDto>> getAll() {
        log.info("getAll");
        List<ReportDto> reports = reportService.getAll();
        return ResponseEntity.ok(reports);
    }

    @PostMapping("/create")
    public ResponseEntity<Void> create(@RequestBody ReportDto report) {
        log.info("create: name={}, serverId={}, type={}", report.getName(), report.getServerId(), report.getReportType().getName());
        reportService.create(report);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/update")
    public ResponseEntity<Void> update(@RequestBody ReportDto report) {
        log.info("update: name={}, serverId={}, type={}", report.getName(), report.getServerId(), report.getReportType().getName());
        reportService.update(report);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        log.info("delete: id={}", id);
        reportService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/getReportTypes")
    public ResponseEntity<List<ReportTypeDto>> getReportTypes() {
        log.info("getReportTypes");
        List<ReportTypeDto> reportTypes = reportService.getReportTypes();
        return ResponseEntity.ok(reportTypes);
    }

    @GetMapping("/getReportPeriods")
    public ResponseEntity<List<ReportPeriodDto>> getReportPeriods() {
        log.info("getReportPeriods");
        List<ReportPeriodDto> reportPeriods = reportService.getReportPeriods();
        return ResponseEntity.ok(reportPeriods);
    }

    @GetMapping("/getReportFrequencies")
    public ResponseEntity<List<ReportFrequencyDto>> getReportFrequencies() {
        log.info("getReportFrequencies");
        List<ReportFrequencyDto> reportFrequencies = reportService.getReportFrequencies();
        return ResponseEntity.ok(reportFrequencies);
    }
}
