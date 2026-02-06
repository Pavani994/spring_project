package org.revature.project.miniproject.repository;

import org.revature.project.miniproject.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepository extends JpaRepository<Project, Long> {
}
