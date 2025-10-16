-- V1__create_airports_table.sql
CREATE TABLE airports (
    id UUID DEFAULT gen_random_uuid() PRIMARY KEY,
    icao VARCHAR(8),
    iata VARCHAR(8),
    name VARCHAR(255) NOT NULL,
    city VARCHAR(128),
    country VARCHAR(128),
    latitude VARCHAR(32),
    longitude VARCHAR(32),
    CONSTRAINT unique_icao_iata UNIQUE (icao, iata)
);

