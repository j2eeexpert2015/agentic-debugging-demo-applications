package org.learningfromexperience.demo.boot.fulfillment;

import java.util.regex.Pattern;

import org.springframework.stereotype.Component;

@Component
public class SkuValidator {

    private static final Pattern SKU_FORMAT = Pattern.compile("SKU-\\d{3}");

    public void validate(String sku) {
        if (!SKU_FORMAT.matcher(sku).matches()) {
            throw new InvalidSkuException("Unknown product code: " + sku);
        }
    }
}
