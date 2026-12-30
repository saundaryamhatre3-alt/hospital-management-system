
package com.example.hospitalmanagement.dto.response;

import com.example.hospitalmanagement.enums.Role;

public class UserResponse {

    private Long id;
    private String name;
    private String email;
    private Role Role;

    public UserResponse() {
    }

    public UserResponse(Long id, String name, String email, Role Role) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.Role = Role;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public Role getRole() {
        return Role;
    }
}

