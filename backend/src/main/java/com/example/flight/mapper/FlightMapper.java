package com.example.flight.mapper;

import com.example.flight.dto.AirportResponse;
import com.example.flight.dto.FlightRequest;
import com.example.flight.dto.FlightResponse;
import com.example.flight.dto.FlightSummary;
import com.example.flight.model.Airport;
import com.example.flight.model.Flight;

public final class FlightMapper {
    private FlightMapper() {}

    public static Flight toEntity(FlightRequest r, Airport departure, Airport destination) {
        if (r == null) return null;
        Flight f = new Flight();
        f.setFlightCode(r.flightCode);
        f.setDepartureAirport(departure);
        f.setDestinationAirport(destination);
        f.setDepartureTime(r.departureTime);
        f.setArrivalTime(r.arrivalTime);
        f.setTotalSeats(r.totalSeats);
        f.setAvailableSeats(r.availableSeats);
        f.setPrice(r.price);
        return f;
    }

    public static FlightResponse toResponse(Flight f) {
        if (f == null) return null;
        FlightResponse r = new FlightResponse();
        r.id = f.getId();
        r.flightCode = f.getFlightCode();
        if (f.getDepartureAirport() != null) r.departureAirport = AirportMapper.toResponse(f.getDepartureAirport());
        if (f.getDestinationAirport() != null) r.destinationAirport = AirportMapper.toResponse(f.getDestinationAirport());
        r.departureTime = f.getDepartureTime();
        r.arrivalTime = f.getArrivalTime();
        r.totalSeats = f.getTotalSeats();
        r.availableSeats = f.getAvailableSeats();
        r.price = f.getPrice();
        r.createdAt = f.getCreatedAt();
        r.updatedAt = f.getUpdatedAt();
        return r;
    }

    public static FlightSummary toSummary(Flight f) {
        if (f == null) return null;
        FlightSummary s = new FlightSummary();
        s.id = f.getId();
        s.flightCode = f.getFlightCode();
        return s;
    }
}
