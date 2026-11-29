package org.learningfromexperience.demo.java.batch;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UncheckedIOException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class OrderFileReader {

    public List<CustomerOrder> read(String resourceName) {
        List<CustomerOrder> orders = new ArrayList<>();
        try (BufferedReader reader = open(resourceName)) {
            reader.readLine();
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.isBlank()) {
                    continue;
                }
                orders.add(toOrder(line));
            }
        } catch (IOException error) {
            throw new UncheckedIOException("Cannot read " + resourceName, error);
        }
        return orders;
    }

    private CustomerOrder toOrder(String line) {
        String[] fields = line.split(",");
        String customerId = fields[0];
        String membershipTier = fields[1];
        BigDecimal merchandiseTotal = new BigDecimal(fields[2]);
        return new CustomerOrder(customerId, membershipTier, merchandiseTotal);
    }

    private BufferedReader open(String resourceName) {
        InputStream input = OrderFileReader.class.getResourceAsStream(resourceName);
        if (input == null) {
            throw new IllegalArgumentException("Resource not found: " + resourceName);
        }
        return new BufferedReader(new InputStreamReader(input, StandardCharsets.UTF_8));
    }
}
