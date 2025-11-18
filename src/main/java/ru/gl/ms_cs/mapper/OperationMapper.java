package ru.gl.ms_cs.mapper;

import org.springframework.stereotype.Component;
import ru.gl.ms_cs.dto.operation.OperationDto;
import ru.gl.ms_cs.dto.operation.OperationTypeDto;
import ru.gl.ms_cs.entity.Operation;

@Component
public class OperationMapper {

    public OperationDto toDto(Operation op) {
        return new OperationDto(
                op.getId(),
                new OperationTypeDto(op.getType().name(), op.getType().getDescription()),
                op.getFk(),
                op.getServer().getId(),
                op.getServer().getName(),
                op.getUser() != null ? op.getUser().getId() : null,
                op.getUser() != null ? op.getUser().getLogin() : "",
                op.getDone()
        );
    }
}
