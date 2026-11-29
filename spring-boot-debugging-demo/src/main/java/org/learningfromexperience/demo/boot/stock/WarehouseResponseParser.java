package org.learningfromexperience.demo.boot.stock;

import java.time.Instant;
import java.time.format.DateTimeParseException;

import org.springframework.stereotype.Component;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@Component
public class WarehouseResponseParser {

    private final ObjectMapper objectMapper;

    public WarehouseResponseParser(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    public WarehouseStock parse(String responseBody) {
        try {
            JsonNode response = objectMapper.readTree(responseBody);
            String sku = response.path("sku").asText();
            int available = response.path("available").asInt();
            Instant updatedAt = Instant.parse(response.path("updatedAt").asText());
            return new WarehouseStock(sku, available, updatedAt);
        } catch (JsonProcessingException | DateTimeParseException error) {
            throw new InvalidWarehouseResponseException("Unreadable warehouse response", error);
        }
    }
}
