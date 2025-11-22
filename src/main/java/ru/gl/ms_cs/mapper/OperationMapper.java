package ru.gl.ms_cs.mapper;

import org.springframework.stereotype.Component;
import ru.gl.ms_cs.dto.operation.OperationDto;
import ru.gl.ms_cs.dto.operation.OperationTypeDto;
import ru.gl.ms_cs.entity.Action;
import ru.gl.ms_cs.entity.Operation;
import ru.gl.ms_cs.entity.Report;
import ru.gl.ms_cs.entity.Task;
import ru.gl.ms_cs.exception.RecordNotFoundException;
import ru.gl.ms_cs.repository.ActionRep;
import ru.gl.ms_cs.repository.ReportRep;
import ru.gl.ms_cs.repository.TaskRep;

@Component
public class OperationMapper {

    private final TaskRep taskRep;
    private final ActionRep actionRep;
    private final ReportRep reportRep;

    public OperationMapper(TaskRep taskRep, ActionRep actionRep, ReportRep reportRep) {
        this.taskRep = taskRep;
        this.actionRep = actionRep;
        this.reportRep = reportRep;
    }

    public OperationDto toDto(Operation op) {

        String fkName = "";
        switch (op.getType()) {
            case TASK -> {
                Task task = taskRep.findById(op.getFk()).orElseThrow(() -> new RecordNotFoundException("Задача не найдена"));
                fkName = task.getType().getDescription();
            }
            case REPORT -> {
                Report report = reportRep.findById(op.getFk()).orElseThrow(() -> new RecordNotFoundException("Отчет не найден"));
                fkName = report.getName();
            }
            case ACTION -> {
                Action action = actionRep.findById(op.getFk()).orElseThrow(() -> new RecordNotFoundException("Действие не найдено"));
                fkName = action.getType().getDescription();
            }
        }
        return new OperationDto(
                op.getId(),
                new OperationTypeDto(op.getType().name(), op.getType().getDescription()),
                op.getFk(),
                op.getServer().getId(),
                op.getServer().getName(),
                op.getUser() != null ? op.getUser().getId() : null,
                op.getUser() != null ? op.getUser().getLogin() : "",
                op.getDone(),
                fkName,
                op.getInfo()
        );
    }
}
