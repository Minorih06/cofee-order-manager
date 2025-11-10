package org.example;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

public class CoffeeOrderManager {
    Map<String, List<Order>> ordersByClients = new HashMap<>();
    TreeMap<LocalDateTime, Order> ordersByDateTime = new TreeMap<>();

    public void addOrder(Order order) {
        if (!ordersByClients.containsKey(order.getEmail())) {
            List<Order> orderList = new ArrayList<>();
            orderList.add(order);
            ordersByClients.put(order.getEmail(), orderList);
        } else {
            List<Order> orderList = ordersByClients.get(order.getEmail());
            orderList.add(order);
        }

        ordersByDateTime.put(order.getOrderTime(), order);

        System.out.printf("Заказ №:%s принят в работу! Текущий статус: %s\n", order.getOrderId(), order.getOrderStatus());
    }

    public void cancelOrder(String orderId) {
        for (Order order : ordersByDateTime.values()) {
            if (order.getOrderId().equals(orderId)) {
                order.setOrderStatus(OrderStatus.CANCELLED);
                System.out.printf("Заказ №:%s отменён...\n", orderId);
            }
        }
    }

    public List<Drinks> getTopDrinksToday() {
        List<Drinks> topFiveDrinksList = new ArrayList<>();

        Map<Drinks, Long> countDrinks = ordersByDateTime.values().stream()
                .collect(Collectors.groupingBy(Order::getDrink, Collectors.counting()));

        return topFiveDrinksList;
    }
}
