package org.revature.project.miniproject.service;

import org.revature.project.miniproject.entity.Task;
import org.revature.project.miniproject.enums.TaskStatus;

import java.util.List;

public interface TaskService {

    // CREATE TASK
    Task createTask(String title,
                    String description,
                    Long userId,
                    Long projectId);

    // UPDATE TASK STATUS (HISTORY SUPPORT READY)
    Task updateTaskStatus(Long taskId,
                          TaskStatus newStatus,
                          String reason);

    // GET TASK BY ID
    Task getTaskById(Long taskId);

    // (OPTIONAL BUT USEFUL)
    List<Task> getAllTasks();
}
