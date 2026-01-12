package com.example.flight.controller;

import com.example.flight.dto.FlightRequest;
import com.example.flight.dto.FlightResponse;
import com.example.flight.mapper.FlightMapper;
import com.example.flight.model.Flight;
import com.example.flight.model.Airport;
import com.example.flight.service.FlightService;
import com.example.flight.service.AirportService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/flights")
public class FlightController {

    private final FlightService flightService;
    private final AirportService airportService;

    public FlightController(FlightService flightService, AirportService airportService) {
        this.flightService = flightService;
        this.airportService = airportService;
    }

    @GetMapping
    public List<FlightResponse> list() { return flightService.findAll().stream().map(FlightMapper::toResponse).toList(); }

    @GetMapping("/{id}")
    public ResponseEntity<FlightResponse> get(@PathVariable Long id) {
        return flightService.findById(id).map(FlightMapper::toResponse).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<FlightResponse> create(@RequestBody FlightRequest req) {
        var auth = org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication();
        boolean isAdmin = auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
        if (!isAdmin) return ResponseEntity.status(org.springframework.http.HttpStatus.FORBIDDEN).build();
        Airport dep = airportService.findById(req.departureAirportId).orElse(null);
        Airport dest = airportService.findById(req.destinationAirportId).orElse(null);
        Flight flight = FlightMapper.toEntity(req, dep, dest);
        Flight saved = flightService.save(flight);
        return ResponseEntity.created(URI.create("/FlightBooking/api/flights/" + saved.getId())).body(FlightMapper.toResponse(saved));
    }

    @PutMapping("/{id}")
    public ResponseEntity<FlightResponse> update(@PathVariable Long id, @RequestBody FlightRequest req) {
        var auth = org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication();
        boolean isAdmin = auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
        if (!isAdmin) return ResponseEntity.status(org.springframework.http.HttpStatus.FORBIDDEN).build();
        return flightService.findById(id).map(existing -> {
            Airport dep = airportService.findById(req.departureAirportId).orElse(null);
            Airport dest = airportService.findById(req.destinationAirportId).orElse(null);
            Flight flight = FlightMapper.toEntity(req, dep, dest);
            flight.setId(id);
            return ResponseEntity.ok(FlightMapper.toResponse(flightService.save(flight)));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        var auth = org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication();
        boolean isAdmin = auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
        if (!isAdmin) return ResponseEntity.status(org.springframework.http.HttpStatus.FORBIDDEN).build();
        flightService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
