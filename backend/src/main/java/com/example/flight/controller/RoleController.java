package com.example.flight.controller;

import com.example.flight.dto.RoleRequest;
import com.example.flight.dto.RoleResponse;
import com.example.flight.mapper.RoleMapper;
import com.example.flight.model.Role;
import com.example.flight.service.RoleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/roles")
public class RoleController {

    private final RoleService roleService;

    public RoleController(RoleService roleService) { this.roleService = roleService; }

    @GetMapping
    public List<RoleResponse> list() { return roleService.findAll().stream().map(RoleMapper::toResponse).toList(); }

    @GetMapping("/{id}")
    public ResponseEntity<RoleResponse> get(@PathVariable Long id) {
        return roleService.findById(id).map(RoleMapper::toResponse).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<RoleResponse> create(@RequestBody RoleRequest req) {
        Role role = RoleMapper.toEntity(req);
        Role saved = roleService.save(role);
        return ResponseEntity.created(URI.create("/FlightBooking/api/roles/" + saved.getId())).body(RoleMapper.toResponse(saved));
    }

    @PutMapping("/{id}")
    public ResponseEntity<RoleResponse> update(@PathVariable Long id, @RequestBody RoleRequest req) {
        return roleService.findById(id).map(existing -> {
            Role role = RoleMapper.toEntity(req);
            role.setId(id);
            return ResponseEntity.ok(RoleMapper.toResponse(roleService.save(role)));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        roleService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
