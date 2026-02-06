package org.revature.project.miniproject.service;

import org.revature.project.miniproject.entity.Project;

public interface ProjectService {

    Project createProject(String name, Long managerId);

    Project getProjectById(Long projectId);
}
