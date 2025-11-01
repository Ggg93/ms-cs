package ru.gl.ms_cs.mapper;

import org.springframework.stereotype.Component;
import ru.gl.ms_cs.dto.report.ReportUserDto;
import ru.gl.ms_cs.entity.ReportUser;

@Component
public class ReportUserMapper {

    public ReportUserDto toDto(ReportUser ru) {
        return new ReportUserDto(
                ru.getId(),
                ru.getReport().getId(),
                ru.getReport().getName(),
                ru.getUser().getId(),
                ru.getUser().getLogin()
        );
    }
}
