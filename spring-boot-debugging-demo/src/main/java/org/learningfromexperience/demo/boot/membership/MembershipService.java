package org.learningfromexperience.demo.boot.membership;

import java.util.Locale;

import org.springframework.stereotype.Service;

@Service
public class MembershipService {

    private final PointsLedger pointsLedger;
    private final TierPolicy tierPolicy;

    public MembershipService(PointsLedger pointsLedger, TierPolicy tierPolicy) {
        this.pointsLedger = pointsLedger;
        this.tierPolicy = tierPolicy;
    }

    public MemberTier tierOf(String memberId) {
        if (memberId == null || memberId.isBlank()) {
            throw new IllegalArgumentException("memberId is required");
        }
        String id = memberId.strip().toUpperCase(Locale.ROOT);
        int points = pointsLedger.totalPoints(id);
        String tier = tierPolicy.tierFor(points);
        return new MemberTier(id, points, tier);
    }
}
