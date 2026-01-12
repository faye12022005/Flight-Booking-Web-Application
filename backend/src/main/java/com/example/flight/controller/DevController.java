package com.example.flight.controller;

import com.example.flight.model.User;
import com.example.flight.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dev")
public class DevController {

    private final UserService userService;

    public DevController(UserService userService) { this.userService = userService; }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        User saved = userService.save(user);
        return ResponseEntity.ok(saved);
    }

    @org.springframework.web.bind.annotation.GetMapping("/ping")
    public ResponseEntity<String> ping() {
        return ResponseEntity.ok("dev-pong");
    }
}
