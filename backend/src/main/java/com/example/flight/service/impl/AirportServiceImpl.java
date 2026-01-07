package com.example.flight.service.impl;

import com.example.flight.model.Airport;
import com.example.flight.repository.AirportRepository;
import com.example.flight.service.AirportService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class AirportServiceImpl implements AirportService {

    private final AirportRepository airportRepository;

    public AirportServiceImpl(AirportRepository airportRepository) {
        this.airportRepository = airportRepository;
    }

    @Override
    public List<Airport> findAll() { return airportRepository.findAll(); }

    @Override
    public Optional<Airport> findById(Long id) { return airportRepository.findById(id); }

    @Override
    public Airport save(Airport airport) { return airportRepository.save(airport); }

    @Override
    public void deleteById(Long id) { airportRepository.deleteById(id); }
}
