package org.example;

public class Main {
    public static void main(String[] args) {
        CoffeeOrderManager coffeeOrderManager = new CoffeeOrderManager();
        Order order1 = new Order("al.bobeshko@yandex.ru", Drinks.AMERICANO, CupSize.MEDIUM, 260990);
        coffeeOrderManager.addOrder(order1);

        Order order2 = new Order("nat.alferova@yandex.ru", Drinks.BUMBLE, CupSize.MEDIUM, 350000);
        coffeeOrderManager.addOrder(order2);

        Order order3 = new Order("d.martzenuk@yandex.ru", Drinks.CAPPUCCINO, CupSize.SMALL, 220990);
        coffeeOrderManager.addOrder(order3);

        Order order4 = new Order("al.bobeshko@yandex.ru", Drinks.BUMBLE, CupSize.MEDIUM, 350000);
        coffeeOrderManager.addOrder(order4);

        coffeeOrderManager.cancelOrder(String.valueOf(order2.getOrderId()));

        System.out.println(coffeeOrderManager.ordersByClients);
        System.out.println();
        System.out.println(coffeeOrderManager.ordersByDateTime);


    }
}
