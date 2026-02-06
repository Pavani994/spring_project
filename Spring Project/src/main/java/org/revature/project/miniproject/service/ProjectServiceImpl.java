package org.revature.project.miniproject.service;

import org.revature.project.miniproject.entity.Project;
import org.revature.project.miniproject.repository.ProjectRepository;
import org.revature.project.miniproject.repository.UserRepository;
import org.revature.project.miniproject.enums.ProjectStatus;
import org.springframework.stereotype.Service;

@Service
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;

    public ProjectServiceImpl(ProjectRepository projectRepository,
                              UserRepository userRepository) {
        this.projectRepository = projectRepository;
        this.userRepository = userRepository;
    }

    @Override
    public Project createProject(String name, Long managerId) {

        Project project = new Project();
        project.setName(name);
        project.setStatus(ProjectStatus.ACTIVE); // ✅ FIXED

        if (managerId != null) {
            userRepository.findById(managerId)
                    .ifPresent(project::setManager);
        }

        return projectRepository.save(project);
    }

    @Override
    public Project getProjectById(Long projectId) {
        return projectRepository.findById(projectId).orElse(null);
    }
}
