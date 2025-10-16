package com.example.airportservice.interfaceadapter.controller;

import com.example.airportservice.domain.model.Airport;
import com.example.airportservice.application.usecase.GetAirportByIcaoUseCase;
import com.example.airportservice.interfaceadapter.dto.AirportResponseDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/airports")
public class AirportController {
    private final GetAirportByIcaoUseCase getAirportByIcaoUseCase;

    public AirportController(GetAirportByIcaoUseCase getAirportByIcaoUseCase) {
        this.getAirportByIcaoUseCase = getAirportByIcaoUseCase;
    }

    @GetMapping("/{icao}")
    public ResponseEntity<AirportResponseDto> getAirportByIcao(@PathVariable String icao) {
        Airport airport = getAirportByIcaoUseCase.execute(icao);
        return ResponseEntity.ok(AirportResponseDto.from(airport));
    }
}
