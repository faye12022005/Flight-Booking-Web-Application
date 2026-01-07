package com.example.flight.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class FlightResponse {
    public Long id;
    public String flightCode;
    public AirportResponse departureAirport;
    public AirportResponse destinationAirport;
    public LocalDateTime departureTime;
    public LocalDateTime arrivalTime;
    public Integer totalSeats;
    public Integer availableSeats;
    public BigDecimal price;
    public LocalDateTime createdAt;
    public LocalDateTime updatedAt;
}
