package org.learningfromexperience.demo.boot.orders;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<CustomerOrder, String> {

    Optional<CustomerOrder> findFirstByRequestKey(String requestKey);

    List<CustomerOrder> findByCustomerIdOrderByCreatedAt(String customerId);
}
