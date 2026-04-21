package com.test.demo;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@org.springframework.stereotype.Repository
public class Repository {

    Set<Product> productList = new HashSet<>();
    Map<Long, Integer> productInventoryRecord = new ConcurrentHashMap<>();

    Set<User> usersList = new HashSet<>();
    Map<Long, Order> orderList = new HashMap<>();

    public Order save(Order order) {
        for (Product product : order.getProducts()) {
            productInventoryRecord.put(product.getProductId(), productInventoryRecord.get(product.getProductId()) - product.getOrderQuantity());
        }
        orderList.put(order.getOrderId(), order);
        return order;
    }

    public void update(Long orderId, Order order) {

        if (orderList.containsKey(orderId)) {
            orderList.put(orderId, order);
        }
    }

    public Order findByOrderId(Long orderId) {
        return orderList.get(orderId);
    }
}
