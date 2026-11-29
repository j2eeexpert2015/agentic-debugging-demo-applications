package org.learningfromexperience.demo.boot.confirmation;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class AuditClient {

    private final String endpoint;

    public AuditClient(@Value("${audit.endpoint:}") String endpoint) {
        this.endpoint = endpoint;
    }

    public void send(String event, String orderId) {
        if (endpoint.isBlank()) {
            throw new AuditUnavailableException("Audit endpoint is not configured");
        }
        // A real client would call the audit endpoint here.
    }
}
