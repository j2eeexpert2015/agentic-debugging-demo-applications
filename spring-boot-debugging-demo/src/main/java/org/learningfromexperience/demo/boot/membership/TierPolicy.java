package org.learningfromexperience.demo.boot.membership;

import java.util.List;

import org.learningfromexperience.demo.boot.membership.MembershipProperties.TierThreshold;
import org.springframework.stereotype.Component;

@Component
public class TierPolicy {

    private static final String NO_TIER = "NONE";

    private final List<TierThreshold> tiers;

    public TierPolicy(MembershipProperties properties) {
        this.tiers = properties.tiers();
    }

    public String tierFor(int points) {
        for (TierThreshold tier : tiers) {
            if (points >= tier.minimumPoints()) {
                return tier.name();
            }
        }
        return NO_TIER;
    }
}
