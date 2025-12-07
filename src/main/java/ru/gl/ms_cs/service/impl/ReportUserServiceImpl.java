package ru.gl.ms_cs.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.gl.ms_cs.dto.report.ReportUserDto;
import ru.gl.ms_cs.entity.Report;
import ru.gl.ms_cs.entity.ReportUser;
import ru.gl.ms_cs.entity.User;
import ru.gl.ms_cs.exception.RecordNotFoundException;
import ru.gl.ms_cs.mapper.ReportUserMapper;
import ru.gl.ms_cs.repository.ReportRep;
import ru.gl.ms_cs.repository.ReportUserRep;
import ru.gl.ms_cs.repository.UserRep;
import ru.gl.ms_cs.service.ReportUserService;
import ru.gl.ms_cs.service.SecurityService;
import ru.gl.ms_cs.service.ServerLogService;

import java.util.Comparator;
import java.util.List;

@Service
public class ReportUserServiceImpl implements ReportUserService {

    private final SecurityService securityService;
    private final ReportUserRep rep;
    private final ReportRep reportRep;
    private final UserRep userRep;
    private final ServerLogService logService;
    private final ReportUserMapper mapper;

    public ReportUserServiceImpl(SecurityService securityService,
                                 ReportUserRep rep,
                                 ReportRep reportRep,
                                 UserRep userRep,
                                 ServerLogService logService,
                                 ReportUserMapper mapper) {
        this.securityService = securityService;
        this.rep = rep;
        this.reportRep = reportRep;
        this.userRep = userRep;
        this.logService = logService;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    @Override
    public List<ReportUserDto> getUsersByReportId(Long reportId) {
        return rep.findAllByReport_Id(reportId).stream()
                .sorted(Comparator.comparing(ReportUser::getId))
                .map(mapper::toDto)
                .toList();
    }

    @Transactional
    @Override
    public Long create(ReportUserDto dto) {
        securityService.ensureAdmin();

        Long reportId = dto.getReportId();
        Long userId = dto.getUserId();
        Report report = reportRep.findById(reportId).orElseThrow(() -> new RecordNotFoundException("Отчет не найден"));
        User user = userRep.findById(userId).orElseThrow(() -> new RecordNotFoundException("Пользователь не найден"));

        ReportUser ru = new ReportUser(null, report, user);
        rep.save(ru);
        logService.logCreation(ru);

        return ru.getId();
    }

    @Transactional
    @Override
    public void delete(ReportUserDto dto) {
        securityService.ensureAdmin();

        Long reportId = dto.getReportId();
        Long userId = dto.getUserId();
        ReportUser ru = rep
                .findByReport_IdAndUser_Id(reportId, userId)
                .orElseThrow(() -> new RecordNotFoundException("Запись не найдена"));
        rep.delete(ru);
        logService.logDeletion(ru);
    }
}
