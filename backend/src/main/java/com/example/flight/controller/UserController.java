package com.example.flight.controller;

import com.example.flight.dto.UserRequest;
import com.example.flight.dto.UserResponse;
import com.example.flight.mapper.UserMapper;
import com.example.flight.model.User;
import com.example.flight.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) { this.userService = userService; }

    @GetMapping
    public List<UserResponse> list() {
        return userService.findAll().stream().map(UserMapper::toResponse).toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> get(@PathVariable Long id) {
        return userService.findById(id)
                .map(UserMapper::toResponse)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<UserResponse> create(@RequestBody UserRequest req) {
        User u = UserMapper.toEntity(req);
        User saved = userService.save(u);
        return ResponseEntity.created(URI.create("/FlightBooking/api/users/" + saved.getId())).body(UserMapper.toResponse(saved));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserResponse> update(@PathVariable Long id, @RequestBody UserRequest req) {
        return userService.findById(id)
                .map(existing -> {
                    User u = UserMapper.toEntity(req);
                    u.setId(id);
                    User saved = userService.save(u);
                    return ResponseEntity.ok(UserMapper.toResponse(saved));
                }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        userService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
