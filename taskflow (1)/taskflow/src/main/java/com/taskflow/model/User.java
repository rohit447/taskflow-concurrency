package com.taskflow.model;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // SRP: username/email for login
    @Column(nullable = false, unique = true)
    private String username;

    // Password will be stored in ENCRYPTED form (BCrypt later)
    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    // Account status (useful for real systems)
    private boolean enabled = true;
}
