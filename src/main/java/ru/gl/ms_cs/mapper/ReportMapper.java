package ru.gl.ms_cs.mapper;

import org.springframework.stereotype.Component;
import ru.gl.ms_cs.dto.report.ReportDto;
import ru.gl.ms_cs.dto.report.ReportFrequencyDto;
import ru.gl.ms_cs.dto.report.ReportPeriodDto;
import ru.gl.ms_cs.dto.report.ReportTypeDto;
import ru.gl.ms_cs.entity.Report;
import ru.gl.ms_cs.entity.Server;
import ru.gl.ms_cs.entity.User;
import ru.gl.ms_cs.enums.ReportFrequency;
import ru.gl.ms_cs.enums.ReportPeriod;
import ru.gl.ms_cs.enums.ReportType;
import ru.gl.ms_cs.exception.RecordNotFoundException;
import ru.gl.ms_cs.repository.ServerRep;
import ru.gl.ms_cs.repository.UserRep;

@Component
public class ReportMapper {

    private final ServerRep serverRep;
    private final UserRep userRep;

    public ReportMapper(ServerRep serverRep, UserRep userRep) {
        this.serverRep = serverRep;
        this.userRep = userRep;
    }

    public ReportDto toDto(Report r) {
        return new ReportDto(
                r.getId(),
                r.getName(),
                new ReportTypeDto(r.getType().name(), r.getType().getDescription()),
                new ReportPeriodDto(r.getPeriod().name(), r.getPeriod().getDescription()),
                new ReportFrequencyDto(r.getFrequency().name(), r.getFrequency().getDescription()),
                r.getServer().getId(),
                r.getServer().getName(),
                r.getUser().getId(),
                r.getUser().getLogin(),
                r.isActive(),
                r.getLastTimeCreated() != null ? r.getLastTimeCreated().toLocalDate() : null,
                r.getNextTime() != null ? r.getNextTime().toLocalDate() : null,
                r.isSaveOnDisk(),
                r.isSendViaEmail()
        );
    }

    public Report toEntity(ReportDto reportDto) {
        ReportType type = ReportType.valueOf(reportDto.getReportType().getName());
        ReportPeriod period = ReportPeriod.valueOf(reportDto.getReportPeriod().getName());
        ReportFrequency frequency = ReportFrequency.valueOf(reportDto.getReportFrequency().getName());

        Server server = serverRep
                .findById(reportDto.getServerId())
                .orElseThrow(() -> new RecordNotFoundException("Сервер не найден"));
        User user = userRep
                .findById(reportDto.getUserId())
                .orElseThrow(() -> new RecordNotFoundException("Пользователь не найден"));

        Report report = new Report();
        report.setId(reportDto.getId());
        report.setName(reportDto.getName());
        report.setServer(server);
        report.setType(type);
        report.setPeriod(period);
        report.setFrequency(frequency);
        report.setUser(user);
        report.setActive(reportDto.isActive());
        report.setLastTimeCreated(reportDto.getLastTimeCreated() != null
                ? reportDto.getLastTimeCreated().atStartOfDay()
                : null);
        report.setNextTime(reportDto.getNextTime() != null
                ? reportDto.getNextTime().atStartOfDay()
                : null);
        report.setSaveOnDisk(reportDto.isSaveOnDisk());
        report.setSendViaEmail(reportDto.isSendViaEmail());
        return report;
    }

}
