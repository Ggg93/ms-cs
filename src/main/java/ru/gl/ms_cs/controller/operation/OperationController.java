package ru.gl.ms_cs.controller.operation;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.gl.ms_cs.dto.operation.OperationDto;
import ru.gl.ms_cs.dto.operation.OperationTypeDto;
import ru.gl.ms_cs.service.OperationService;

import java.util.List;

@RestController
@RequestMapping("/api/operation")
public class OperationController {

    private static final Logger log = LoggerFactory.getLogger(OperationController.class);
    private final OperationService operationService;

    public OperationController(OperationService operationService) {
        this.operationService = operationService;
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<OperationDto>> getAll() {
        log.info("getAll");
        List<OperationDto> operations = operationService.getAll();
        return ResponseEntity.ok(operations);
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<OperationDto> get(@PathVariable Long id) {
        log.info("get: id={}", id);
        OperationDto operation = operationService.get(id);
        return ResponseEntity.ok(operation);
    }

    @GetMapping("/getOperationsTypes")
    public ResponseEntity<List<OperationTypeDto>> getOperationTypes() {
        log.info("getOperationTypes");
        List<OperationTypeDto> operationTypes = operationService.getOperationTypes();
        return ResponseEntity.ok(operationTypes);
    }
}
