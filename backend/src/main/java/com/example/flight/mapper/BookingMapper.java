package com.example.flight.mapper;

import com.example.flight.dto.BookingRequest;
import com.example.flight.dto.BookingResponse;
import com.example.flight.dto.FlightSummary;
import com.example.flight.dto.UserSummary;
import com.example.flight.model.Booking;
import com.example.flight.model.Flight;
import com.example.flight.model.User;

import java.math.BigDecimal;

public final class BookingMapper {
    private BookingMapper() {}

    public static Booking toEntity(BookingRequest r, User user, Flight flight, BigDecimal totalPrice) {
        if (r == null) return null;
        Booking b = new Booking();
        b.setUser(user);
        b.setFlight(flight);
        b.setSeatCount(r.seatCount);
        b.setTotalPrice(totalPrice);
        return b;
    }

    public static BookingResponse toResponse(Booking b) {
        if (b == null) return null;
        BookingResponse r = new BookingResponse();
        r.id = b.getId();
        r.user = UserMapper.toSummary(b.getUser());
        r.flight = FlightMapper.toSummary(b.getFlight());
        r.seatCount = b.getSeatCount();
        r.totalPrice = b.getTotalPrice();
        r.status = b.getStatus();
        r.bookingTime = b.getBookingTime();
        return r;
    }
}
