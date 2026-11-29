package org.learningfromexperience.demo.boot.confirmation;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class AuditService {

    private final AuditClient auditClient;

    public AuditService(AuditClient auditClient) {
        this.auditClient = auditClient;
    }

    public void recordConfirmation(String orderId) {
        auditClient.send("ORDER_CONFIRMED", orderId);
    }
}
