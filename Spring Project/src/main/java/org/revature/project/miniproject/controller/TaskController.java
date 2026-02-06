package org.revature.project.miniproject.controller;

import org.revature.project.miniproject.entity.Task;
import org.revature.project.miniproject.enums.TaskStatus;
import org.revature.project.miniproject.service.TaskService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    // CREATE TASK
    @PostMapping(consumes = "application/json", produces = "application/json")
    public Task createTask(@RequestBody Map<String, Object> payload) {

        String title = (String) payload.get("title");
        String description = (String) payload.get("description");
        Long userId = ((Number) payload.get("userId")).longValue();
        Long projectId = ((Number) payload.get("projectId")).longValue();

        return taskService.createTask(title, description, userId, projectId);
    }

    // UPDATE TASK STATUS
    @PutMapping("/{id}/status")
    public Task updateStatus(@PathVariable Long id,
                             @RequestParam TaskStatus status,
                             @RequestParam(required = false) String reason) {
        return taskService.updateTaskStatus(id, status, reason);
    }


    // GET TASK
    @GetMapping("/{id}")
    public Task getTask(@PathVariable Long id) {
        return taskService.getTaskById(id);
    }
}
