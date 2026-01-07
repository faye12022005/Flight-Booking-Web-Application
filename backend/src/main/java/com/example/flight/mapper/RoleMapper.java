package com.example.flight.mapper;

import com.example.flight.dto.RoleRequest;
import com.example.flight.dto.RoleResponse;
import com.example.flight.model.Role;

public final class RoleMapper {
    private RoleMapper() {}

    public static Role toEntity(RoleRequest r) {
        if (r == null) return null;
        Role role = new Role();
        role.setName(r.name);
        return role;
    }

    public static RoleResponse toResponse(Role role) {
        if (role == null) return null;
        RoleResponse r = new RoleResponse();
        r.id = role.getId();
        r.name = role.getName();
        return r;
    }
}
