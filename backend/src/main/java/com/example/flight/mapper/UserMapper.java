package com.example.flight.mapper;

import com.example.flight.dto.UserRequest;
import com.example.flight.dto.UserResponse;
import com.example.flight.dto.UserSummary;
import com.example.flight.model.User;

public final class UserMapper {

    private UserMapper() {}

    public static User toEntity(UserRequest r) {
        if (r == null) return null;
        User u = new User();
        u.setEmail(r.email);
        u.setPassword(r.password);
        u.setFullName(r.fullName);
        u.setPhone(r.phone);
        return u;
    }

    public static UserResponse toResponse(User u) {
        if (u == null) return null;
        UserResponse r = new UserResponse();
        r.id = u.getId();
        r.email = u.getEmail();
        r.fullName = u.getFullName();
        r.phone = u.getPhone();
        r.status = u.getStatus();
        r.createdAt = u.getCreatedAt();
        r.updatedAt = u.getUpdatedAt();
        return r;
    }

    public static UserSummary toSummary(User u) {
        if (u == null) return null;
        UserSummary s = new UserSummary();
        s.id = u.getId();
        s.email = u.getEmail();
        s.fullName = u.getFullName();
        return s;
    }
}
