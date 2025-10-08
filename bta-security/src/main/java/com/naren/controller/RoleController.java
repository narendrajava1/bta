package com.naren.controller;

import com.naren.entity.Role;
import com.naren.service.RoleService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/roles")
public class RoleController {

    private final RoleService roleService;

    public RoleController(RoleService roleService) {
        this.roleService = roleService;
    }

    // Create a new role
    @PostMapping
    public ResponseEntity<Role> createRole(@RequestParam String name) {
        Role role = roleService.createRole(name.toUpperCase());
        return new ResponseEntity<>(role, HttpStatus.CREATED);
    }

    // List all roles
    @GetMapping
    public ResponseEntity<List<Role>> getAllRoles() {
        return ResponseEntity.ok(roleService.getAllRoles());
    }
}
