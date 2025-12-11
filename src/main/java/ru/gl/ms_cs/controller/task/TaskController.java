package ru.gl.ms_cs.controller.task;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.gl.ms_cs.dto.operation.OperationDto;
import ru.gl.ms_cs.dto.session.SessionDto;
import ru.gl.ms_cs.dto.task.TaskDto;
import ru.gl.ms_cs.dto.task.TaskTypeDto;
import ru.gl.ms_cs.enums.OperationFilterType;
import ru.gl.ms_cs.enums.OperationSortType;
import ru.gl.ms_cs.enums.SessionSortType;
import ru.gl.ms_cs.enums.TaskSortType;
import ru.gl.ms_cs.service.TaskService;

import java.util.List;

@RestController
@RequestMapping("/api/task")
public class TaskController {

    private static final Logger log = LoggerFactory.getLogger(TaskController.class);
    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<?> get(@PathVariable Long id) {
        log.info("get: id={}", id);
        TaskDto task = taskService.get(id);
        return ResponseEntity.ok(task);
    }

    @GetMapping("/getAll")
    public ResponseEntity<?> getAll() {
        log.info("getAll");
        List<TaskDto> task = taskService.getAll();
        return ResponseEntity.ok(task);
    }

    @PostMapping("/create")
    public ResponseEntity<?> create(@RequestBody TaskDto task) {
        log.info("create: serverId={}, type={}", task.getServerId(), task.getType().getName());
        taskService.create(task);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        log.info("delete: id={}", id);
        taskService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/getTaskTypes")
    public ResponseEntity<List<TaskTypeDto>> getTaskTypes() {
        log.info("getTaskTypes");
        List<TaskTypeDto> taskTypes = taskService.getTaskTypes();
        return ResponseEntity.ok(taskTypes);
    }

    @GetMapping("/getSortTypes")
    public ResponseEntity<List<TaskSortType>> getSortTypes() {
        log.info("getSortTypes");
        List<TaskSortType> sortTypes = taskService.getSortTypes();
        return ResponseEntity.ok(sortTypes);
    }

    @GetMapping("/getTasksPaged")
    public ResponseEntity<Page<TaskDto>> getTasksPaged(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "ID_DESC") TaskSortType sortType) {
        log.info("getTasksPaged: page={}, size={}, sortType={}", page, size, sortType);
        Page<TaskDto> tasks = taskService.getTasksPaged(page, size, sortType);
        return ResponseEntity.ok(tasks);
    }
}
