package com.example.airportservice.infrastructure.persistence;

import com.example.airportservice.domain.model.Airport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AirportRepository extends JpaRepository<Airport, String> {
    Optional<Airport> findById(String icao);
}
