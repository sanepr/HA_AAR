package com.example.airportservice.infrastructure.web;

import com.example.airportservice.domain.model.Airport;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

@Component
public class AviationApiClient {
    private static final Logger log = LoggerFactory.getLogger(AviationApiClient.class);
    private final WebClient webClient;
    private final String apiBaseUrl;
    private final String apiKey;

    public AviationApiClient(
            @Value("${aviationapi.base-url:https://aviationapi.com/airport-info}") String apiBaseUrl,
            @Value("${aviationapi.api-key}") String apiKey) {
        this.apiBaseUrl = apiBaseUrl;
        this.apiKey = apiKey;
        this.webClient = WebClient.builder()
                .baseUrl(apiBaseUrl)
                .build();
    }

    public AviationApiClient(String apiBaseUrl, String apiKey, WebClient webClient) {
        this.apiBaseUrl = apiBaseUrl;
        this.apiKey = apiKey;
        this.webClient = webClient != null ? webClient : WebClient.builder().baseUrl(apiBaseUrl).build();
    }

    @CircuitBreaker(name = "aviationApi", fallbackMethod = "fallbackAirport")
    @Retry(name = "aviationApi")
    public Airport fetchAirportByIcao(String icao) {
        log.info("Fetching airport info for ICAO: {} from AviationAPI", icao);
        String url = this.apiBaseUrl + "?apt=" + icao;
        log.info("Request URL: {}", url);
        try {
            String json = webClient.get()
                    .uri(url)
                    .retrieve()
                    .bodyToMono(String.class)
                    .block();
            log.info("Raw JSON response for ICAO {}: {}", icao, json);
            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(json);
            JsonNode airportNode = root.path(icao).get(0);
            if (airportNode == null || airportNode.isMissingNode()) {
                log.error("Could not find airport info in JSON for ICAO {}", icao);
                throw new RuntimeException("No airport info found for ICAO " + icao); // Throw to trigger retry/circuit breaker
            }
            Airport airport = new Airport();
            airport.setIcao(airportNode.path("icao_ident").asText());
            airport.setIata(airportNode.path("faa_ident").asText());
            airport.setName(airportNode.path("facility_name").asText());
            airport.setCity(airportNode.path("city").asText());
            airport.setCountry("United States");
            log.info("Parsed airport object for ICAO {}: {}", icao, airport);
            return airport;
        } catch (WebClientResponseException e) {
            log.error("Error fetching airport from AviationAPI: {}", e.getMessage());
            throw e; // Rethrow to trigger retry/circuit breaker
        } catch (Exception e) {
            log.error("Unexpected error: {}", e.getMessage());
            throw new RuntimeException(e); // Rethrow to trigger retry/circuit breaker
        }
    }

    public Airport fallbackAirport(String icao, Throwable t) {
        log.warn("Fallback triggered for ICAO {}: {}", icao, t.getMessage());
        return null;
    }
}
