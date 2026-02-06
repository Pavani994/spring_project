package org.revature.project.miniproject.repository;

import org.revature.project.miniproject.entity.TaskHistory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskHistoryRepository
        extends JpaRepository<TaskHistory, Long> {
}
