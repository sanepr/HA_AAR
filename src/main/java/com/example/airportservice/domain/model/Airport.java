package com.example.airportservice.domain.model;

import jakarta.persistence.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "airports")
@Schema(description = "Airport details DTO")
public class Airport {
    @Id
    @Column(length = 8)
    @Schema(description = "ICAO code", example = "KJFK")
    private String icao;

    @Column(length = 8)
    @Schema(description = "IATA code", example = "JFK")
    private String iata;

    @Column(nullable = false)
    @Schema(description = "Airport name", example = "John F Kennedy International Airport")
    private String name;

    @Column
    @Schema(description = "City", example = "New York")
    private String city;

    @Column
    @Schema(description = "Country", example = "United States")
    private String country;

    @Column
    @Schema(description = "Latitude", example = "40.6413")
    private String latitude;

    @Column
    @Schema(description = "Longitude", example = "-73.7781")
    private String longitude;
}
