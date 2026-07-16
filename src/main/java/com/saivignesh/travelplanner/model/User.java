package com.saivignesh.travelplanner.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "users")
@Data // Lombok automatically generates getters, setters, and constructors behind the scenes
@NoArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(unique = true, nullable = false)
    private String email;

    // This defines whether the user has WRITE access (Team Lead) or READ access (Member)
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role; 
    
    public enum Role {
        TEAM_LEAD,
        MEMBER
    }
}
