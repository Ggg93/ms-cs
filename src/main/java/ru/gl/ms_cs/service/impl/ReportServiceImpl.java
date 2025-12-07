package ru.gl.ms_cs.service.impl;

import static ru.gl.ms_cs.report.ReportUtils.*;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.gl.ms_cs.dto.report.*;
import ru.gl.ms_cs.entity.Report;
import ru.gl.ms_cs.enums.ReportFrequency;
import ru.gl.ms_cs.enums.ReportPeriod;
import ru.gl.ms_cs.enums.ReportType;
import ru.gl.ms_cs.exception.BadRequestException;
import ru.gl.ms_cs.exception.RecordNotFoundException;
import ru.gl.ms_cs.mapper.ReportMapper;
import ru.gl.ms_cs.report.ReportUtils;
import ru.gl.ms_cs.repository.ReportRep;
import ru.gl.ms_cs.service.ReportService;
import ru.gl.ms_cs.service.SecurityService;
import ru.gl.ms_cs.service.ServerLogService;
import ru.gl.ms_cs.service.report.builder.ReportBuilder;
import ru.gl.ms_cs.util.StringUtils;

import java.util.*;

@Service
public class ReportServiceImpl implements ReportService {

    private static final Logger log = LoggerFactory.getLogger(ReportServiceImpl.class);
    private final SecurityService securityService;
    private final ReportRep reportRep;
    private final ReportMapper reportMapper;
    private final ReportUtils reportUtils;
    private final ServerLogService serverLogService;

    public ReportServiceImpl(SecurityService securityService,
                             ReportRep reportRep,
                             ReportMapper reportMapper,
                             ReportUtils reportUtils,
                             ServerLogService serverLogService) {
        this.securityService = securityService;
        this.reportRep = reportRep;
        this.reportMapper = reportMapper;
        this.reportUtils = reportUtils;
        this.serverLogService = serverLogService;
    }

    @Transactional(readOnly = true)
    @Override
    public List<ReportDto> getAll() {
        return reportRep.findAll().stream()
                .sorted(Comparator.comparing(Report::getId))
                .map(reportMapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    @Override
    public ReportDto get(Long id) {
        Report report = reportRep.findById(id).orElseThrow(() -> new RecordNotFoundException("Отчет не найден"));
        return reportMapper.toDto(report);
    }

    @Transactional
    @Override
    public Long create(ReportDto reportDto) {
        securityService.ensureAdmin();
        validateReportDto(reportDto);

        Report report = reportMapper.toEntity(reportDto);
        reportRep.save(report);
        serverLogService.logCreation(report);
        return report.getId();
    }

    @Transactional
    @Override
    public void update(ReportDto reportDto) {
        securityService.ensureAdmin();
        validateReportDto(reportDto);

        Report report = reportMapper.toEntity(reportDto);
        Report reportBeforeChanges = reportRep
                .findById(reportDto.getId())
                .orElseThrow(() -> new RecordNotFoundException("Отчет не найден"));

        reportRep.save(report);
        serverLogService.logUpdate(reportBeforeChanges, report);
    }

    @Transactional
    @Override
    public void delete(Long id) {
        securityService.ensureAdmin();

        Report report = reportRep
                .findById(id)
                .orElseThrow(() -> new RecordNotFoundException("Отчет не найден"));
        reportRep.delete(report);
        serverLogService.logDeletion(report);
    }

    @Transactional(readOnly = true)
    @Override
    public List<ReportTypeDto> getReportTypes() {
        return Arrays.stream(ReportType.values())
                .map(type -> new ReportTypeDto(type.name(), type.getDescription()))
                .toList();
    }

    @Transactional(readOnly = true)
    @Override
    public List<ReportPeriodDto> getReportPeriods() {
        return Arrays.stream(ReportPeriod.values())
                .map(type -> new ReportPeriodDto(type.name(), type.getDescription()))
                .toList();
    }

    @Transactional(readOnly = true)
    @Override
    public List<ReportFrequencyDto> getReportFrequencies() {
        return Arrays.stream(ReportFrequency.values())
                .map(type -> new ReportFrequencyDto(type.name(), type.getDescription()))
                .toList();
    }

    @Transactional
    @Override
    public ReportFileDto printReport(Long reportId) {
        Report report = reportRep.findById(reportId).orElseThrow(() -> new RecordNotFoundException("Отчет не найден"));
        ReportFileDto file = reportUtils.makeReport(report);
        return file;
    }

    void validateReportDto(ReportDto report) {
        if (report == null) throw new BadRequestException("Отчет отсутствует");
        if (StringUtils.isNullOrEmpty(report.getName())) throw new BadRequestException("Отчету не присвоено имя");
        if (report.getName().contains("..") || report.getName().contains("/"))
            throw new BadRequestException("Недопустимое имя отчета");
        if (report.getReportType() == null) throw new BadRequestException("У отчета нет типа");
        if (report.getReportPeriod() == null) throw new BadRequestException("У отчета нет периода");
        if (report.getReportFrequency() == null) throw new BadRequestException("У отчета нет частоты");
        if (report.getServerId() == null) throw new BadRequestException("Отчету не присвоен сервер");
        if (report.getUserId() == null) throw new BadRequestException("Отчету не присвоен пользователь");
    }
}
