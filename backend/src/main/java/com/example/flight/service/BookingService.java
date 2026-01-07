package com.example.flight.service;

import com.example.flight.model.Booking;

import java.util.List;
import java.util.Optional;

public interface BookingService {
    List<Booking> findAll();
    Optional<Booking> findById(Long id);
    List<Booking> findByUserId(Long userId);
    List<Booking> findByFlightId(Long flightId);
    Booking save(Booking booking);
    void deleteById(Long id);
}
