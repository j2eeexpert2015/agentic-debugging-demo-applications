package org.learningfromexperience.demo.java.batch;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.learningfromexperience.demo.java.batch.BatchPricingService.Invoice;

public class BatchDiscountApp {

    private static final List<String> CUSTOMERS_TO_REVIEW = List.of("CUST-0426", "CUST-0427", "CUST-0428");

    public static void main(String[] args) {
        List<CustomerOrder> orders = new OrderFileReader().read("/batch/orders.csv");
        BatchPricingService pricingService = new BatchPricingService();

        Map<String, Invoice> invoices = new HashMap<>();
        BigDecimal totalPayable = BigDecimal.ZERO;
        for (CustomerOrder order : orders) {
            Invoice invoice = pricingService.price(order);
            invoices.put(invoice.customerId(), invoice);
            totalPayable = totalPayable.add(invoice.payable());
        }

        System.out.println("Processed orders: " + orders.size());
        System.out.println("Total payable:    " + totalPayable);
        System.out.println();
        System.out.println("Customer service review:");
        for (String customerId : CUSTOMERS_TO_REVIEW) {
            Invoice invoice = invoices.get(customerId);
            System.out.printf("  %s  tier=%s  total=%s  discount=%s  payable=%s%n",
                    invoice.customerId(), invoice.membershipTier(), invoice.merchandiseTotal(),
                    invoice.discount(), invoice.payable());
        }
    }
}
