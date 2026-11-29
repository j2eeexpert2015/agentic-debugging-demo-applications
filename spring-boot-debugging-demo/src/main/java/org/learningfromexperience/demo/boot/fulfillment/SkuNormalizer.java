package org.learningfromexperience.demo.boot.fulfillment;

import org.springframework.stereotype.Component;

@Component
public class SkuNormalizer {

    public String normalize(String sku) {
        if (sku == null) {
            return "";
        }
        String trimmed = sku.strip();
        String upperCase = trimmed.toUpperCase();
        return upperCase.replace("-", "");
    }
}
