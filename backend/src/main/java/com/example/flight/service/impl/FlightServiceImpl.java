package com.example.flight.service.impl;

import com.example.flight.model.Flight;
import com.example.flight.repository.FlightRepository;
import com.example.flight.service.FlightService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class FlightServiceImpl implements FlightService {

    private final FlightRepository flightRepository;

    public FlightServiceImpl(FlightRepository flightRepository) {
        this.flightRepository = flightRepository;
    }

    @Override
    public List<Flight> findAll() { return flightRepository.findAll(); }

    @Override
    public Optional<Flight> findById(Long id) { return flightRepository.findById(id); }

    @Override
    public Optional<Flight> findByFlightCode(String code) { return flightRepository.findByFlightCode(code); }

    @Override
    public Flight save(Flight flight) { return flightRepository.save(flight); }

    @Override
    public void deleteById(Long id) { flightRepository.deleteById(id); }
}
