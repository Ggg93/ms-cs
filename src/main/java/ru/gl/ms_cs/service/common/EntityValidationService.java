package ru.gl.ms_cs.service.common;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import ru.gl.ms_cs.entity.Action;
import ru.gl.ms_cs.entity.Report;
import ru.gl.ms_cs.entity.Task;
import ru.gl.ms_cs.entity.common.ServerRelated;
import ru.gl.ms_cs.enums.OperationType;
import ru.gl.ms_cs.repository.ActionRep;
import ru.gl.ms_cs.repository.ReportRep;
import ru.gl.ms_cs.repository.TaskRep;

import java.util.Optional;

@Service
public class EntityValidationService {

    private static final Logger log = LoggerFactory.getLogger(EntityValidationService.class);
    private final ActionRep actionRep;
    private final ReportRep reportRep;
    private final TaskRep taskRep;

    public EntityValidationService(ActionRep actionRep, ReportRep reportRep, TaskRep taskRep) {
        this.actionRep = actionRep;
        this.reportRep = reportRep;
        this.taskRep = taskRep;
    }

    public Optional<ServerRelated> findByTypeAndId(OperationType type, Long id) {
        switch (type) {
            case ACTION -> {
                return actionRep.findById(id).map(a -> (ServerRelated) a);
            }
            case REPORT -> {
                return reportRep.findById(id).map(r -> (ServerRelated) r);
            }
            case TASK -> {
                return taskRep.findById(id).map(t -> (ServerRelated) t);
            }
            default -> {
                log.error("Тип {} не может быть использован", type);
                throw new IllegalArgumentException("Тип недоступен");
            }
        }
    }
}
