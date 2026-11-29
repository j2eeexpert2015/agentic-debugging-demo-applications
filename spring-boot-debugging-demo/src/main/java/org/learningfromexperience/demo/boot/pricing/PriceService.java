package org.learningfromexperience.demo.boot.pricing;

import java.math.BigDecimal;
import java.util.Locale;
import java.util.Optional;

import org.springframework.stereotype.Service;

@Service
public class PriceService {

    private final PriceCache priceCache;
    private final PriceRepository priceRepository;

    public PriceService(PriceCache priceCache, PriceRepository priceRepository) {
        this.priceCache = priceCache;
        this.priceRepository = priceRepository;
    }

    public PriceQuote priceFor(String productCode, String region) {
        String code = normalize(productCode, "productCode");
        String regionCode = normalize(region, "region");
        PriceKey key = new PriceKey(code, regionCode);

        Optional<BigDecimal> cached = priceCache.find(key);
        if (cached.isPresent()) {
            return new PriceQuote(code, regionCode, cached.get());
        }

        BigDecimal price = priceRepository.findPrice(code, regionCode)
                .orElseThrow(() -> new IllegalArgumentException("No price for " + code + " in " + regionCode));
        priceCache.put(key, price);
        return new PriceQuote(code, regionCode, price);
    }

    private String normalize(String value, String name) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(name + " is required");
        }
        return value.strip().toUpperCase(Locale.ROOT);
    }
}
