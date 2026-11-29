package org.learningfromexperience.demo.boot.confirmation;

public class AuditUnavailableException extends RuntimeException {

    public AuditUnavailableException(String message) {
        super(message);
    }
}
