package com.example.flight.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class BookingResponse {
    public Long id;
    public UserSummary user;
    public FlightSummary flight;
    public Integer seatCount;
    public BigDecimal totalPrice;
    public String status;
    public LocalDateTime bookingTime;
}
