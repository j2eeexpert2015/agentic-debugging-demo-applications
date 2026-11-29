package org.learningfromexperience.demo.boot.loyalty;

import java.math.BigDecimal;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class LoyaltyPointsService {

    private final int pointsPerHundred;

    public LoyaltyPointsService(@Value("${loyalty.points-per-hundred}") int pointsPerHundred) {
        this.pointsPerHundred = pointsPerHundred;
    }

    public int pointsFor(BigDecimal eligibleAmount) {
        if (eligibleAmount == null || eligibleAmount.signum() < 0) {
            throw new IllegalArgumentException("Eligible amount must not be negative");
        }
        int hundreds = eligibleAmount.intValue() / 100;
        return hundreds * pointsPerHundred;
    }
}
