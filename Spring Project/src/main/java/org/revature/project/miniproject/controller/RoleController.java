package org.revature.project.miniproject.controller;

import org.revature.project.miniproject.entity.Role;
import org.revature.project.miniproject.service.RoleService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/roles")
public class RoleController {

    private final RoleService roleService;

    public RoleController(RoleService roleService) {
        this.roleService = roleService;
    }

    // CREATE ROLE
    @PostMapping
    public Role createRole(@RequestBody Role role) {
        return roleService.createRole(role.getName());
    }

    // GET ALL ROLES
    @GetMapping
    public List<Role> getAllRoles() {
        return roleService.getAllRoles();
    }
}
