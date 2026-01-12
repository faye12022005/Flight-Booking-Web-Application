package com.example.flight.controller;

import com.example.flight.dto.AirportRequest;
import com.example.flight.dto.AirportResponse;
import com.example.flight.mapper.AirportMapper;
import com.example.flight.model.Airport;
import com.example.flight.service.AirportService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/airports")
public class AirportController {

    private final AirportService airportService;

    public AirportController(AirportService airportService) { this.airportService = airportService; }

    @GetMapping
    public List<AirportResponse> list() { return airportService.findAll().stream().map(AirportMapper::toResponse).toList(); }

    @GetMapping("/{id}")
    public ResponseEntity<AirportResponse> get(@PathVariable Long id) {
        return airportService.findById(id).map(AirportMapper::toResponse).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<AirportResponse> create(@RequestBody AirportRequest req) {
        var auth = org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication();
        boolean isAdmin = auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
        if (!isAdmin) return ResponseEntity.status(org.springframework.http.HttpStatus.FORBIDDEN).build();
        Airport airport = AirportMapper.toEntity(req);
        Airport saved = airportService.save(airport);
        return ResponseEntity.created(URI.create("/FlightBooking/api/airports/" + saved.getId())).body(AirportMapper.toResponse(saved));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AirportResponse> update(@PathVariable Long id, @RequestBody AirportRequest req) {
        var auth = org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication();
        boolean isAdmin = auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
        if (!isAdmin) return ResponseEntity.status(org.springframework.http.HttpStatus.FORBIDDEN).build();
        return airportService.findById(id).map(existing -> {
            Airport airport = AirportMapper.toEntity(req);
            airport.setId(id);
            return ResponseEntity.ok(AirportMapper.toResponse(airportService.save(airport)));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        var auth = org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication();
        boolean isAdmin = auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
        if (!isAdmin) return ResponseEntity.status(org.springframework.http.HttpStatus.FORBIDDEN).build();
        airportService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
