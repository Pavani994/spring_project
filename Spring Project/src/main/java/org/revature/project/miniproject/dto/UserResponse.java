package org.revature.project.miniproject.dto;

import org.revature.project.miniproject.enums.UserStatus;

public class UserResponse {

    private Long id;
    private String name;
    private String email;
    private UserStatus status;
    private String roleName;

    public UserResponse(Long id, String name, String email, UserStatus status, String roleName) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.status = status;
        this.roleName = roleName;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public UserStatus getStatus() { return status; }
    public String getRoleName() { return roleName; }
}
