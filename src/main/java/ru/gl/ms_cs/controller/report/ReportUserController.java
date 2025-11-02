package ru.gl.ms_cs.controller.report;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.gl.ms_cs.dto.report.ReportUserDto;
import ru.gl.ms_cs.service.ReportUserService;

import java.util.List;

@RestController
@RequestMapping("/api/reportUser")
public class ReportUserController {

    private static final Logger log = LoggerFactory.getLogger(ReportUserController.class);
    private final ReportUserService service;

    public ReportUserController(ReportUserService service) {
        this.service = service;
    }

    @GetMapping("/getUsersByReportId/{id}")
    public ResponseEntity<List<ReportUserDto>> getUsersByReportId(@PathVariable Long id) {
        log.info("getUsersByReportId: reportId={}", id);
        List<ReportUserDto> data = service.getUsersByReportId(id);
        return ResponseEntity.ok(data);
    }

    @PostMapping("/create")
    public ResponseEntity<Void> create(@RequestBody ReportUserDto dto) {
        log.info("create: reportId={}, userId={}", dto.getReportId(), dto.getUserId());
        service.create(dto);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/delete")
    public ResponseEntity<Void> delete(@RequestBody ReportUserDto dto) {
        log.info("delete: reportId={}, userId={}", dto.getReportId(), dto.getUserId());
        service.delete(dto);
        return ResponseEntity.noContent().build();
    }
}
