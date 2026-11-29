package org.learningfromexperience.demo.boot.pricing;

import java.math.BigDecimal;
import java.util.Map;
import java.util.Optional;

import org.springframework.stereotype.Component;

@Component
public class PriceRepository {

    private final Map<String, BigDecimal> regionalPrices = Map.of(
            "P-208|EAST", new BigDecimal("499.00"),
            "P-208|WEST", new BigDecimal("549.00"),
            "P-311|EAST", new BigDecimal("1299.00"),
            "P-311|WEST", new BigDecimal("1349.00"));

    public Optional<BigDecimal> findPrice(String productCode, String region) {
        String row = productCode + "|" + region;
        BigDecimal price = regionalPrices.get(row);
        return Optional.ofNullable(price);
    }
}
