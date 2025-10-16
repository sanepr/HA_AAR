package com.example.airportservice.integration;

import com.example.airportservice.domain.model.Airport;
import com.example.airportservice.infrastructure.web.AviationApiClient;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class AirportControllerIntegrationTest {
    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AviationApiClient aviationApiClient;

    @Test
    void testGetAirportByIcao_Success() throws Exception {
        Airport airport = new Airport("KJFK", "JFK", "John F Kennedy International Airport", "New York", "United States", "40.6413", "-73.7781");
        Mockito.when(aviationApiClient.fetchAirportByIcao("KJFK")).thenReturn(airport);

        mockMvc.perform(get("/api/airports/KJFK"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.icao").value("KJFK"))
                .andExpect(jsonPath("$.name").value("John F Kennedy International Airport"));
    }

    @Test
    void testGetAirportByIcao_NotFound() throws Exception {
        Mockito.when(aviationApiClient.fetchAirportByIcao("XXXX")).thenReturn(null);

        mockMvc.perform(get("/api/airports/XXXX"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("Not Found"))
                .andExpect(jsonPath("$.message").value("Airport not found for ICAO: XXXX"));
    }
}
