package com.example.flight.controller;

import com.example.flight.dto.BookingRequest;
import com.example.flight.dto.BookingResponse;
import com.example.flight.mapper.BookingMapper;
import com.example.flight.model.Booking;
import com.example.flight.model.User;
import com.example.flight.model.Flight;
import com.example.flight.service.BookingService;
import com.example.flight.service.UserService;
import com.example.flight.service.FlightService;
import java.math.BigDecimal;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.http.HttpStatus;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService bookingService;
    private final UserService userService;
    private final FlightService flightService;

    public BookingController(BookingService bookingService, UserService userService, FlightService flightService) {
        this.bookingService = bookingService;
        this.userService = userService;
        this.flightService = flightService;
    }

    @GetMapping
    public List<BookingResponse> list() { 
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        boolean isAdmin = auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
        if (!isAdmin) throw new org.springframework.web.server.ResponseStatusException(HttpStatus.FORBIDDEN);
        return bookingService.findAll().stream().map(BookingMapper::toResponse).toList(); }

    @GetMapping("/{id}")
    public ResponseEntity<BookingResponse> get(@PathVariable Long id) {
        return bookingService.findById(id).map(BookingMapper::toResponse).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<BookingResponse> create(@RequestBody BookingRequest req) {
        var optUser = userService.findById(req.userId);
        if (optUser.isEmpty()) return ResponseEntity.badRequest().build();
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        boolean isAdmin = auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
        String current = auth.getName();
        if (!isAdmin && !optUser.get().getEmail().equalsIgnoreCase(current)) return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        User user = optUser.get();
        Flight flight = flightService.findById(req.flightId).orElse(null);
        BigDecimal total = (flight != null && flight.getPrice() != null) ? flight.getPrice().multiply(BigDecimal.valueOf(req.seatCount)) : BigDecimal.ZERO;
        Booking booking = BookingMapper.toEntity(req, user, flight, total);
        Booking saved = bookingService.save(booking);
        return ResponseEntity.created(URI.create("/FlightBooking/api/bookings/" + saved.getId())).body(BookingMapper.toResponse(saved));
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookingResponse> update(@PathVariable Long id, @RequestBody BookingRequest req) {
        var opt = bookingService.findById(id);
        if (opt.isEmpty()) 
            return ResponseEntity.notFound().build();
        var existing = opt.get();
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        boolean isAdmin = auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
        String current = auth.getName();
        if (!isAdmin && (existing.getUser() == null || !existing.getUser().getEmail().equalsIgnoreCase(current))) 
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        
        User user = userService.findById(req.userId).orElse(null);
        Flight flight = flightService.findById(req.flightId).orElse(null);
        BigDecimal total = (flight != null && flight.getPrice() != null) ? flight.getPrice().multiply(BigDecimal.valueOf(req.seatCount)) : BigDecimal.ZERO;
        Booking booking = BookingMapper.toEntity(req, user, flight, total);
        booking.setId(id);
        return ResponseEntity.ok(BookingMapper.toResponse(bookingService.save(booking)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        var opt = bookingService.findById(id);
        if (opt.isEmpty()) return ResponseEntity.notFound().build();
        var existing = opt.get();
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        boolean isAdmin = auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
        String current = auth.getName();
        if (!isAdmin && (existing.getUser() == null || !existing.getUser().getEmail().equalsIgnoreCase(current))) return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        bookingService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
