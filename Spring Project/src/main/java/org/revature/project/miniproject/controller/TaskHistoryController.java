package org.revature.project.miniproject.controller;

import org.revature.project.miniproject.entity.TaskHistory;
import org.revature.project.miniproject.repository.TaskHistoryRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/task-history")
public class TaskHistoryController {

    private final TaskHistoryRepository taskHistoryRepository;

    public TaskHistoryController(TaskHistoryRepository taskHistoryRepository) {
        this.taskHistoryRepository = taskHistoryRepository;
    }

    @GetMapping
    public List<TaskHistory> getAllHistory() {
        return taskHistoryRepository.findAll();
    }
}
