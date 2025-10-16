package com.example.airportservice.infrastructure.web;

import com.example.airportservice.domain.model.Airport;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import static org.junit.jupiter.api.Assertions.*;

class AviationApiClientTest {
    private WebClient webClient;
    private AviationApiClient aviationApiClient;

    @BeforeEach
    void setUp() {
        webClient = Mockito.mock(WebClient.class, Mockito.RETURNS_DEEP_STUBS);
        aviationApiClient = new AviationApiClient("http://fake-url", "fake-key", webClient);
    }

    @Test
    void fetchAirportByIcao_success() {
        String icao = "KJFK";
        String json = "{\"KJFK\":[{\"icao_ident\":\"KJFK\",\"faa_ident\":\"JFK\",\"facility_name\":\"John F Kennedy International Airport\",\"city\":\"New York\"}]}";
        Mockito.when(webClient.get().uri(Mockito.anyString()).retrieve().bodyToMono(String.class)).thenReturn(Mono.just(json));

        Airport airport = aviationApiClient.fetchAirportByIcao(icao);
        assertNotNull(airport);
        assertEquals("KJFK", airport.getIcao());
        assertEquals("JFK", airport.getIata());
        assertEquals("John F Kennedy International Airport", airport.getName());
        assertEquals("New York", airport.getCity());
    }

    @Test
    void fetchAirportByIcao_notFound() {
        String icao = "XXXX";
        String json = "{\"XXXX\":[]}";
        Mockito.when(webClient.get().uri(Mockito.anyString()).retrieve().bodyToMono(String.class)).thenReturn(Mono.just(json));

        assertThrows(RuntimeException.class, () -> aviationApiClient.fetchAirportByIcao(icao));
    }

    @Test
    void fetchAirportByIcao_apiError() {
        String icao = "KJFK";
        Mockito.when(webClient.get().uri(Mockito.anyString()).retrieve().bodyToMono(String.class)).thenReturn(Mono.error(new RuntimeException("API error")));

        assertThrows(RuntimeException.class, () -> aviationApiClient.fetchAirportByIcao(icao));
    }
}
