package com.hpexpress.server.dto;

import java.util.UUID;

public class UserDTO {
    private UUID id;
    private String name;
    private String phone;
    private String role;

    public UserDTO(UUID id, String name, String phone, String role) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.role = role;
    }

    public UUID getId() { return id; }
    public String getName() { return name; }
    public String getPhone() { return phone; }
    public String getRole() { return role; }
}