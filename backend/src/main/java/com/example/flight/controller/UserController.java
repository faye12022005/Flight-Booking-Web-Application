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
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.http.HttpStatus;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) { this.userService = userService; }

    @GetMapping
    public List<UserResponse> list() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        boolean isAdmin = auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
        if (!isAdmin) throw new org.springframework.web.server.ResponseStatusException(HttpStatus.FORBIDDEN);
        return userService.findAll().stream().map(UserMapper::toResponse).toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> get(@PathVariable Long id) {
        var opt = userService.findById(id);
        if (opt.isEmpty()) return ResponseEntity.notFound().build();
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        boolean isAdmin = auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
        String current = auth.getName();
        if (!isAdmin && !opt.get().getEmail().equalsIgnoreCase(current)) return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        return ResponseEntity.ok(UserMapper.toResponse(opt.get()));
    }

    @PostMapping
    public ResponseEntity<UserResponse> create(@RequestBody UserRequest req) {
        User u = UserMapper.toEntity(req);
        User saved = userService.save(u);
        return ResponseEntity.created(URI.create("/FlightBooking/api/users/" + saved.getId())).body(UserMapper.toResponse(saved));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserResponse> update(@PathVariable Long id, @RequestBody UserRequest req) {
        var opt = userService.findById(id);
        if (opt.isEmpty()) return ResponseEntity.notFound().build();
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        boolean isAdmin = auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
        String current = auth.getName();
        if (!isAdmin && !opt.get().getEmail().equalsIgnoreCase(current)) return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        User u = UserMapper.toEntity(req);
        u.setId(id);
        User saved = userService.save(u);
        return ResponseEntity.ok(UserMapper.toResponse(saved));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        var opt = userService.findById(id);
        if (opt.isEmpty()) return ResponseEntity.notFound().build();
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        boolean isAdmin = auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
        String current = auth.getName();
        if (!isAdmin && !opt.get().getEmail().equalsIgnoreCase(current)) return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        userService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/me")
    public ResponseEntity<UserResponse> me() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();
        return userService.findByEmail(email)
                .map(UserMapper::toResponse)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    @PutMapping("/me")
    public ResponseEntity<UserResponse> updateMe(@RequestBody UserRequest req) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();
        var opt = userService.findByEmail(email);
        if (opt.isEmpty()) return ResponseEntity.notFound().build();
        User u = opt.get();
        if (req.fullName != null) u.setFullName(req.fullName);
        if (req.phone != null) u.setPhone(req.phone);
        if (req.password != null && !req.password.isBlank()) u.setPassword(req.password);
        User saved = userService.save(u);
        return ResponseEntity.ok(UserMapper.toResponse(saved));
    }
}
