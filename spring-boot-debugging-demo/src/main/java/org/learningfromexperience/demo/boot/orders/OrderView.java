package org.learningfromexperience.demo.boot.orders;

public record OrderView(String id, String customerId, String requestKey, boolean confirmed) {

    public static OrderView from(CustomerOrder order) {
        return new OrderView(order.getId(), order.getCustomerId(), order.getRequestKey(), order.isConfirmed());
    }
}
