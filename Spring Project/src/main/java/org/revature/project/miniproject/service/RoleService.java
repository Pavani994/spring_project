package org.revature.project.miniproject.service;

import org.revature.project.miniproject.entity.Role;

import java.util.List;

public interface RoleService {

    Role createRole(String name);

    List<Role> getAllRoles();
}
