package org.revature.project.miniproject.controller;

import org.revature.project.miniproject.entity.Project;
import org.revature.project.miniproject.service.ProjectService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/projects")
public class ProjectController {

    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    // CREATE PROJECT
    @PostMapping(consumes = "application/json", produces = "application/json")
    public Project createProject(@RequestBody Map<String, Object> payload) {

        String name = (String) payload.get("name");

        Long managerId = null;
        if (payload.get("managerId") != null) {
            managerId = ((Number) payload.get("managerId")).longValue();
        }

        return projectService.createProject(name, managerId);
    }

    // GET PROJECT BY ID
    @GetMapping("/{id}")
    public Project getProject(@PathVariable Long id) {
        return projectService.getProjectById(id);
    }
}
