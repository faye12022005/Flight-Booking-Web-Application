package com.example.flight.service;

import com.example.flight.model.Flight;

import java.util.List;
import java.util.Optional;

public interface FlightService {
    List<Flight> findAll();
    Optional<Flight> findById(Long id);
    Optional<Flight> findByFlightCode(String code);
    Flight save(Flight flight);
    void deleteById(Long id);
}
