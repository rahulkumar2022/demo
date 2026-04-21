package com.test.demo;

import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final Repository repository;

    public OrderService(Repository repository) {
        this.repository = repository;
    }

    public Order createOrder(Order order) {
        for (Product product : order.getProducts()) {
            Integer inventory = repository.productInventoryRecord.get(product.getProductId());
            if (inventory == null || inventory < product.getOrderQuantity()) {
                throw new IllegalArgumentException("Insufficient quantity available for product: " + product.getProductName());
            }
        }
        return repository.save(order);
    }

    public void update(Long orderId, OrderStatus status) {
        Order order = repository.orderList.get(orderId);
        if (order != null) {
            order.setOrderStatus(status);
            repository.update(orderId, order);
        }
    }

    public Order getOrder(Long orderId) {
        return repository.findByOrderId(orderId);
    }
}
