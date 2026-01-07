package com.example.flight.mapper;

import com.example.flight.dto.AirportRequest;
import com.example.flight.dto.AirportResponse;
import com.example.flight.model.Airport;

public final class AirportMapper {
    private AirportMapper() {}

    public static Airport toEntity(AirportRequest r) {
        if (r == null) return null;
        Airport a = new Airport();
        a.setCode(r.code);
        a.setName(r.name);
        a.setCity(r.city);
        a.setCountry(r.country);
        return a;
    }

    public static AirportResponse toResponse(Airport a) {
        if (a == null) return null;
        AirportResponse r = new AirportResponse();
        r.id = a.getId();
        r.code = a.getCode();
        r.name = a.getName();
        r.city = a.getCity();
        r.country = a.getCountry();
        return r;
    }
}
