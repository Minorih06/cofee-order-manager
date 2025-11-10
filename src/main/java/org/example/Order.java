package org.example;

import lombok.Data;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class Order {
    private String orderId;
    private String email;
    private Drinks drink;
    private CupSize cupSize;
    private int price;
    private LocalDateTime orderTime;
    private OrderStatus orderStatus;

    public Order(String email, Drinks drink, CupSize cupSize, int price) {
        this.orderId = String.valueOf(UUID.randomUUID());
        this.email = email;
        this.drink = drink;
        this.cupSize = cupSize;
        this.price = price;
        this.orderTime = LocalDateTime.now();
        this.orderStatus = OrderStatus.PENDING;
    }

    @Override
    public String toString() {
        return """
                Order:
                orderId = %s,
                email = '%s',
                drink = '%s',
                cupSize = %s,
                price = %f,
                orderTime = '%s',
                orderStatus = %s
                
                """
                .formatted(orderId, email, drink, cupSize,((double) price) / 1000, orderTime, orderStatus);
    }
}
