package com.example.airportservice.interfaceadapter.dto;

import com.example.airportservice.domain.model.Airport;

public record AirportResponseDto(
        String icao,
        String iata,
        String name,
        String city,
        String country
) {
    public static AirportResponseDto from(Airport airport) {
        return new AirportResponseDto(
                airport.getIcao(),
                airport.getIata(),
                airport.getName(),
                airport.getCity(),
                airport.getCountry()
        );
    }
}
