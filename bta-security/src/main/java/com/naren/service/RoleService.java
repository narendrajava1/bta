package com.naren.service;

import com.naren.entity.Role;

import java.util.List;

public interface RoleService {
    Role createRole(String roleName);
    List<Role> getAllRoles();
}
