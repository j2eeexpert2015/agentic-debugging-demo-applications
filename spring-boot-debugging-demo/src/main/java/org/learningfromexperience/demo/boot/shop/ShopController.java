package org.learningfromexperience.demo.boot.shop;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/shop")
public class ShopController {

    private final OrderPlacementService placementService;
    private final ShopOrderService orderService;
    private final InvoiceService invoiceService;
    private final OrderHistoryService historyService;
    private final ProductRepository productRepository;

    public ShopController(OrderPlacementService placementService, ShopOrderService orderService,
            InvoiceService invoiceService, OrderHistoryService historyService, ProductRepository productRepository) {
        this.placementService = placementService;
        this.orderService = orderService;
        this.invoiceService = invoiceService;
        this.historyService = historyService;
        this.productRepository = productRepository;
    }

    @PostMapping("/orders")
    public ShopOrderView placeOrder(@RequestBody PlaceOrderRequest request) {
        return placementService.placeOrder(request);
    }

    @GetMapping("/orders/{orderNumber}")
    public ShopOrderView order(@PathVariable String orderNumber) {
        return orderService.details(orderNumber);
    }

    @GetMapping("/orders/{orderNumber}/invoice")
    public Invoice invoice(@PathVariable String orderNumber) {
        return invoiceService.invoiceFor(orderNumber);
    }

    @GetMapping("/customers/{customerId}/orders")
    public List<ShopOrderView> ordersOfCustomer(@PathVariable String customerId) {
        return orderService.ordersOf(customerId);
    }

    @GetMapping("/customers/{customerId}/order-history")
    public List<OrderSummary> orderHistory(@PathVariable String customerId) {
        return historyService.history(customerId);
    }

    @GetMapping("/products")
    public List<ProductStock> products() {
        return productRepository.findAll().stream()
                .map(product -> new ProductStock(product.getSku(), product.getName(), product.getPrice(), product.getStock()))
                .toList();
    }

    public record ProductStock(String sku, String name, java.math.BigDecimal price, int stock) {
    }
}
