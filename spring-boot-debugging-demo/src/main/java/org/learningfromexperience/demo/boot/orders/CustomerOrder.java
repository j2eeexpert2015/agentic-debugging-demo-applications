package org.learningfromexperience.demo.boot.orders;

import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "customer_orders")
public class CustomerOrder {

    @Id
    private String id;

    @Column(nullable = false)
    private String customerId;

    private String requestKey;

    private boolean confirmed;

    @Column(nullable = false)
    private Instant createdAt;

    protected CustomerOrder() {
    }

    public CustomerOrder(String id, String customerId, String requestKey) {
        this.id = id;
        this.customerId = customerId;
        this.requestKey = requestKey;
        this.createdAt = Instant.now();
    }

    public void confirm() {
        this.confirmed = true;
    }

    public String getId() {
        return id;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getRequestKey() {
        return requestKey;
    }

    public boolean isConfirmed() {
        return confirmed;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
