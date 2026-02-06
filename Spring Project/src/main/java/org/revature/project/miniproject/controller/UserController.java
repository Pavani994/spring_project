package org.revature.project.miniproject.controller;

import org.revature.project.miniproject.entity.User;
import org.revature.project.miniproject.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // CREATE USER (JSON BASED – SAFE)
    @PostMapping(consumes = "application/json", produces = "application/json")
    public User createUser(@RequestBody Map<String, Object> payload) {

        String name = (String) payload.get("name");
        String email = (String) payload.get("email");
        Integer roleId = (Integer) payload.get("roleId");

        return userService.createUser(name, email, roleId.longValue());
    }

    // GET USER BY ID
    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    // UPDATE USER STATUS
    @PutMapping("/{id}/status")
    public User updateStatus(@PathVariable Long id,
                             @RequestParam String status) {
        return userService.updateUserStatus(id,
                org.revature.project.miniproject.enums.UserStatus.valueOf(status));
    }
}
