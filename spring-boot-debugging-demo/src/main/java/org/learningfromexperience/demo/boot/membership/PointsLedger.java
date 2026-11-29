package org.learningfromexperience.demo.boot.membership;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Component;

@Component
public class PointsLedger {

    private final Map<String, List<Integer>> pointEntries = Map.of(
            "M-1001", List.of(400, 350, 250),
            "M-1002", List.of(600, 150));

    public int totalPoints(String memberId) {
        List<Integer> entries = pointEntries.get(memberId);
        if (entries == null) {
            throw new IllegalArgumentException("Unknown member: " + memberId);
        }
        int total = 0;
        for (int points : entries) {
            total = total + points;
        }
        return total;
    }
}
