package com.naren.mappers;

import com.naren.entity.Role;
import com.naren.entity.User;
import com.naren.entity.UserModel;
import lombok.RequiredArgsConstructor;
import org.mapstruct.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring", imports = {HashSet.class})
public abstract class UserMapper {
    @Autowired
    protected BCryptPasswordEncoder passwordEncoder;


    /**
     * Map UserModel to User entity
     */
    @Mapping(target = "password", expression = "java(passwordEncoder.encode(userModel.getPassword()))")
    @Mapping(target = "roles", expression = "java(mapRoles(userModel.getRoles(), availableRoles))")
    @Mapping(target = "username", source = "userModel.name")
    public abstract User toEntity(UserModel userModel, Set<Role> availableRoles);

    /**
     * Helper method to map role names to Role entities
     */
    protected Set<Role> mapRoles(Set<String> roleNames, Set<Role> availableRoles) {
        Set<Role> roles = new HashSet<>();
        if (roleNames != null) {
            for (String roleName : roleNames) {
                availableRoles.stream()
                        .filter(r -> r.getName().equals(roleName))
                        .findFirst()
                        .ifPresent(roles::add);
            }
        }
        return roles;
    }


    /**
     * Map User entity to UserModel
     */
    @Mapping(target = "name", source = "user.username")
    @Mapping(target = "roles", expression = "java(mapRolesToNames(user.getRoles()))")
    @Mapping(target = "password", ignore = true) // do not expose password in DTO
    public abstract UserModel toModel(User user);

    /**
     * Helper method to map Role entities to role names
     */
    protected Set<String> mapRolesToNames(Set<Role> roles) {
        if (roles == null) {
            return new HashSet<>();
        }
        return roles.stream()
                .map(Role::getName)
                .collect(Collectors.toSet());
    }
}
