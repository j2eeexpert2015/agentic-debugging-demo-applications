package org.learningfromexperience.demo.boot.stock;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class WarehouseClient {

    private static final Logger log = LoggerFactory.getLogger(WarehouseClient.class);

    private final WarehouseResponseParser responseParser;

    public WarehouseClient(WarehouseResponseParser responseParser) {
        this.responseParser = responseParser;
    }

    public WarehouseStock stockFor(String sku) {
        try {
            String responseBody = fetch(sku);
            return responseParser.parse(responseBody);
        } catch (RuntimeException error) {
            log.warn("Warehouse stock not available for {}, using 0", sku);
            return WarehouseStock.unavailable(sku);
        }
    }

    private String fetch(String sku) {
        // Stands in for an HTTP call to the warehouse system: the responses are files on the classpath.
        String resource = "/warehouse/" + sku + ".json";
        try (InputStream input = WarehouseClient.class.getResourceAsStream(resource)) {
            if (input == null) {
                throw new IllegalStateException("Warehouse has no record of " + sku);
            }
            return new String(input.readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException error) {
            throw new UncheckedIOException("Warehouse call failed for " + sku, error);
        }
    }
}
