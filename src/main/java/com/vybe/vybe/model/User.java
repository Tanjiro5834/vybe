package com.vybe.vybe.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String passwordHash;

    //NEW FIELD
    @Column(name = "avatar_url")
    private String avatarUrl;

    private LocalDateTime createdAt;
    private LocalDateTime lastLoginAt;

    private boolean enabled = true;
}
