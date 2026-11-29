package org.learningfromexperience.demo.boot.pricing;

import java.util.Objects;

public final class PriceKey {

    private final String productCode;
    private final String region;

    public PriceKey(String productCode, String region) {
        this.productCode = productCode;
        this.region = region;
    }

    public String productCode() {
        return productCode;
    }

    public String region() {
        return region;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceKey that)) {
            return false;
        }
        return Objects.equals(productCode, that.productCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(productCode);
    }

    @Override
    public String toString() {
        return productCode + "@" + region;
    }
}
