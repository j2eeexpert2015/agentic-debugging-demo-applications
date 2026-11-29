package org.learningfromexperience.demo.boot.membership;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties(MembershipProperties.class)
public class MembershipConfiguration {
}
