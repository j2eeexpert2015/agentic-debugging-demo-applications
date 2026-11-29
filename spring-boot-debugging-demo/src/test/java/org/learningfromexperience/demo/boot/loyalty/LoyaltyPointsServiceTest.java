package org.learningfromexperience.demo.boot.loyalty;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.NONE)
@Tag("demo-failing")
class LoyaltyPointsServiceTest {

    @Autowired
    private LoyaltyPointsService loyaltyPointsService;

    @Test
    void awardsPointsInProportionToTheEligibleAmount() {
        int points = loyaltyPointsService.pointsFor(new BigDecimal("250.00"));

        assertEquals(25, points);
    }
}
