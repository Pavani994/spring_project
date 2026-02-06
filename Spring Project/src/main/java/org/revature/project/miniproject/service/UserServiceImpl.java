package org.revature.project.miniproject.service;

import org.revature.project.miniproject.entity.Role;
import org.revature.project.miniproject.entity.User;
import org.revature.project.miniproject.enums.UserStatus;
import org.revature.project.miniproject.repository.RoleRepository;
import org.revature.project.miniproject.repository.UserRepository;
import org.revature.project.miniproject.service.UserService;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    public UserServiceImpl(UserRepository userRepository,
                           RoleRepository roleRepository) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
    }

    @Override
    public User createUser(String name, String email, Long roleId) {

        // email duplicate check
        if (userRepository.existsByEmail(email)) {
            return null;
        }

        Optional<Role> roleOpt = roleRepository.findById(roleId);
        if (roleOpt.isEmpty()) {
            return null;
        }

        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setRole(roleOpt.get());
        user.setStatus(UserStatus.ACTIVE);

        return userRepository.save(user);
    }

    @Override
    public User getUserById(Long userId) {

        Optional<User> userOpt = userRepository.findById(userId);
        return userOpt.orElse(null);
    }

    @Override
    public User updateUserStatus(Long userId, UserStatus status) {

        Optional<User> userOpt = userRepository.findById(userId);
        if (userOpt.isEmpty()) {
            return null;
        }

        User user = userOpt.get();
        user.setStatus(status);

        return userRepository.save(user);
    }
}
