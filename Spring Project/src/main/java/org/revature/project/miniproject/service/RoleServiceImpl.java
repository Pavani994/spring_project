package org.revature.project.miniproject.service;

import org.revature.project.miniproject.entity.Role;
import org.revature.project.miniproject.repository.RoleRepository;
import org.revature.project.miniproject.service.RoleService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;

    public RoleServiceImpl(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    @Override
    public Role createRole(String name) {

        // duplicate role check
        if (roleRepository.existsByName(name)) {
            return null;
        }

        Role role = new Role();
        role.setName(name);

        return roleRepository.save(role);
    }

    @Override
    public List<Role> getAllRoles() {
        return roleRepository.findAll();
    }
}
