package com.hpexpress.server.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue
    private UUID id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String phone;

    private String password;

    @Column(nullable = false)
    private String role; // client, driver, admin, hr, accounts, manager, chairman

    @Column(name = "is_active")
    private boolean isActive = true;

    @Column(name = "created_at", updatable = false)
    private Instant createdAt = Instant.now();

    @Column(name = "updated_at")
    private Instant updatedAt = Instant.now();

    @Column(name = "last_login")
    private Instant lastLogin;

    @Column(name = "otp_code")
    private String otpCode;

    @Column(name = "otp_expiry")
    private Instant otpExpiry;
}