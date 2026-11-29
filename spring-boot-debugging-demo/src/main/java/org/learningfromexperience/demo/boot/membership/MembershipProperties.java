package org.learningfromexperience.demo.boot.membership;

import java.util.List;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties("membership")
public record MembershipProperties(List<TierThreshold> tiers) {

    public record TierThreshold(String name, int minimumPoints) {
    }
}
