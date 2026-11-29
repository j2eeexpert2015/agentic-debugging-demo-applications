package org.learningfromexperience.demo.boot.pricing;

import java.math.BigDecimal;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Component;

@Component
public class PriceCache {

    private final Map<PriceKey, BigDecimal> prices = new ConcurrentHashMap<>();

    public Optional<BigDecimal> find(PriceKey key) {
        BigDecimal price = prices.get(key);
        return Optional.ofNullable(price);
    }

    public void put(PriceKey key, BigDecimal price) {
        prices.put(key, price);
    }

    public void clear() {
        prices.clear();
    }
}
