package org.learningfromexperience.demo.boot.demo;

import org.learningfromexperience.demo.boot.orders.CustomerOrder;
import org.learningfromexperience.demo.boot.orders.OrderRepository;
import org.learningfromexperience.demo.boot.pricing.PriceCache;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DemoDataService implements ApplicationRunner {

    private final OrderRepository orderRepository;
    private final PriceCache priceCache;

    public DemoDataService(OrderRepository orderRepository, PriceCache priceCache) {
        this.orderRepository = orderRepository;
        this.priceCache = priceCache;
    }

    @Override
    public void run(ApplicationArguments args) {
        reset();
    }

    @Transactional
    public void reset() {
        orderRepository.deleteAllInBatch();
        orderRepository.save(new CustomerOrder("ORD-1001", "CUST-300", null));
        orderRepository.save(new CustomerOrder("ORD-1002", "CUST-300", null));
        priceCache.clear();
    }
}
