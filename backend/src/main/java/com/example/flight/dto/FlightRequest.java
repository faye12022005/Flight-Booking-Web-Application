package com.example.flight.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class FlightRequest {
    public String flightCode;
    public Long departureAirportId;
    public Long destinationAirportId;
    public LocalDateTime departureTime;
    public LocalDateTime arrivalTime;
    public Integer totalSeats;
    public Integer availableSeats;
    public BigDecimal price;
}
