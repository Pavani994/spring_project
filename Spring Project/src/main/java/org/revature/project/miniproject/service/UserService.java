package org.revature.project.miniproject.service;

import org.revature.project.miniproject.entity.User;
import org.revature.project.miniproject.enums.UserStatus;

public interface UserService {

    User createUser(String name, String email, Long roleId);

    User getUserById(Long userId);

    User updateUserStatus(Long userId, UserStatus status);
}
