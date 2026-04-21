package com.test.demo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Order {

    Long orderId;
    Long userId;
    @Builder.Default
    List<Product> products = new ArrayList<>();
    long orderTime;
    double orderValue;
    @Builder.Default
    OrderStatus orderStatus = OrderStatus.PENDING;

}
