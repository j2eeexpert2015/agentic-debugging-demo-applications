package org.learningfromexperience.demo.boot.demo;

import org.learningfromexperience.demo.boot.orders.CustomerOrder;
import org.learningfromexperience.demo.boot.orders.OrderRepository;
import org.learningfromexperience.demo.boot.pricing.PriceCache;
import org.learningfromexperience.demo.boot.shop.ShopDemoData;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DemoDataService implements ApplicationRunner {

    private final OrderRepository orderRepository;
    private final PriceCache priceCache;
    private final ShopDemoData shopDemoData;

    public DemoDataService(OrderRepository orderRepository, PriceCache priceCache, ShopDemoData shopDemoData) {
        this.orderRepository = orderRepository;
        this.priceCache = priceCache;
        this.shopDemoData = shopDemoData;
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
        shopDemoData.reset();
    }
}
