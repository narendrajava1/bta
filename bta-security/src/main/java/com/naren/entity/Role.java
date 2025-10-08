package com.naren.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "roles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;  // e.g. "ROLE_ADMIN", "ROLE_USER"
    private String description;
    @ManyToMany(mappedBy = "roles")
    @JsonBackReference //ignored during serialization to prevent recursion.
    private Set<User> users = new HashSet<>();
}
