package com.example.airportservice.application.usecase;

import com.example.airportservice.domain.model.Airport;
import com.example.airportservice.exception.AirportNotFoundException;
import com.example.airportservice.infrastructure.web.AviationApiClient;
import com.example.airportservice.infrastructure.persistence.AirportRepository;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class GetAirportByIcaoUseCase {
    private final AirportRepository airportRepository;
    private final AviationApiClient aviationApiClient;

    public GetAirportByIcaoUseCase(
            AirportRepository airportRepository,
            AviationApiClient aviationApiClient
    ) {
        this.airportRepository = airportRepository;
        this.aviationApiClient = aviationApiClient;
    }

    @Cacheable(value = "airports", key = "#icao")
    public Airport execute(String icao) {
        return airportRepository.findById(icao)
            .orElseGet(() -> fetchAndCacheAirport(icao));
    }

    private Airport fetchAndCacheAirport(String icao) {
        Airport airport = aviationApiClient.fetchAirportByIcao(icao);
        if (airport == null) {
            throw new AirportNotFoundException("Airport not found for ICAO: " + icao);
        }
        airportRepository.save(airport);
        return airport;
    }
}
