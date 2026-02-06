package org.revature.project.miniproject.service;

import org.revature.project.miniproject.entity.Task;
import org.revature.project.miniproject.enums.TaskStatus;

public interface TaskHistoryService {

    void recordHistory(Task task,
                       TaskStatus oldStatus,
                       TaskStatus newStatus);
}
