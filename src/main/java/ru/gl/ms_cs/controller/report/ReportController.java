package ru.gl.ms_cs.controller.report;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.gl.ms_cs.dto.report.ReportDto;
import ru.gl.ms_cs.dto.report.ReportFrequencyDto;
import ru.gl.ms_cs.dto.report.ReportPeriodDto;
import ru.gl.ms_cs.dto.report.ReportTypeDto;
import ru.gl.ms_cs.service.ReportService;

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
