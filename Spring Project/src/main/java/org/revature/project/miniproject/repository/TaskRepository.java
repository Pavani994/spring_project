package org.revature.project.miniproject.repository;

import org.revature.project.miniproject.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
}
