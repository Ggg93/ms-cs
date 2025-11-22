package ru.gl.ms_cs.controller.operation;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.gl.ms_cs.dto.operation.OperationDto;
import ru.gl.ms_cs.dto.operation.OperationTypeDto;
import ru.gl.ms_cs.enums.OperationFilterType;
import ru.gl.ms_cs.enums.OperationSortType;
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

    @GetMapping("/getOperationTypes")
    public ResponseEntity<List<OperationTypeDto>> getOperationTypes() {
        log.info("getOperationTypes");
        List<OperationTypeDto> operationTypes = operationService.getOperationTypes();
        return ResponseEntity.ok(operationTypes);
    }

    @GetMapping("/getSortTypes")
    public ResponseEntity<List<OperationSortType>> getSortTypes() {
        log.info("getSortTypes");
        List<OperationSortType> types = operationService.getSortTypes();
        return ResponseEntity.ok(types);
    }

    @GetMapping("/getFilterTypes")
    public ResponseEntity<List<OperationFilterType>> getFilterTypes() {
        log.info("getFilterTypes");
        List<OperationFilterType> types = operationService.getFilterTypes();
        return ResponseEntity.ok(types);
    }

    @GetMapping("/getOperationsPaged")
    public ResponseEntity<Page<OperationDto>> getOperationsPaged(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "ID_DESC") OperationSortType sortType,
            @RequestParam(defaultValue = "ALL") OperationFilterType filterType) {
        log.info("getOperationsPaged: page={}, size={}, sortType={}, filterType={}", page, size, sortType, filterType);
        Page<OperationDto> operations = operationService.getOperationsPaged(page, size, sortType, filterType);
        return ResponseEntity.ok(operations);
    }
}
