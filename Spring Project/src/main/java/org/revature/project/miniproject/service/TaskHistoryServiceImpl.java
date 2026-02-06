package org.revature.project.miniproject.service;

import org.revature.project.miniproject.entity.Task;
import org.revature.project.miniproject.entity.TaskHistory;
import org.revature.project.miniproject.enums.TaskStatus;
import org.revature.project.miniproject.repository.TaskHistoryRepository;
import org.revature.project.miniproject.service.TaskHistoryService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class TaskHistoryServiceImpl implements TaskHistoryService {

    private final TaskHistoryRepository taskHistoryRepository;

    public TaskHistoryServiceImpl(TaskHistoryRepository taskHistoryRepository) {
        this.taskHistoryRepository = taskHistoryRepository;
    }

    @Override
    public void recordHistory(Task task,
                              TaskStatus oldStatus,
                              TaskStatus newStatus) {

        System.out.println("✅ HISTORY METHOD HIT");

        TaskHistory history = new TaskHistory();
        history.setTask(task);
        history.setOldStatus(oldStatus);
        history.setNewStatus(newStatus);
        history.setChangedAt(LocalDateTime.now());

        taskHistoryRepository.save(history);
    }
}
