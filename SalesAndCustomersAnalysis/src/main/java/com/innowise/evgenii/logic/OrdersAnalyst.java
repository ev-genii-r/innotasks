package com.innowise.evgenii.logic;

import com.innowise.evgenii.entities.Customer;
import com.innowise.evgenii.entities.Order;
import com.innowise.evgenii.entities.OrderItem;
import com.innowise.evgenii.entities.OrderStatus;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class OrdersAnalyst {

    //List of unique cities where orders came from
    public static List<String> getUniqueCities(List<Order>  orders) {
        return orders.stream()
                .map(order -> order.getCustomer().getCity())
                .collect(Collectors.toSet())
                .stream().toList();
    }

    //Total income for all completed orders
    public static double getTotalIncome(List<Order>  orders) {
        return orders.stream()
            .filter(order -> order.getStatus() == OrderStatus.DELIVERED)
            .map(order -> order.getItems()
                    .stream().map(item
                            -> item.getPrice()*item.getQuantity())
                    .mapToDouble(Double::doubleValue)
                    .sum())
                .mapToDouble(Double::doubleValue).sum();
    }

    //The most popular product by sales
    public static String getMostPopularProduct(List<Order>  orders) {
       return orders.stream()
               .flatMap(order -> order.getItems().stream())
               .collect(Collectors
                       .groupingBy(OrderItem::getProductName,
                               Collectors.summingInt(OrderItem::getQuantity)))
               .entrySet().stream()
               .max(Map.Entry.comparingByValue())
               .map(Map.Entry::getKey).orElse("none");
    }

    //Average check for successfully delivered orders
    public static double getAverageCheckForDeliveredOrders(List<Order>  orders) {
        return orders.stream()
            .filter(order -> order.getStatus() == OrderStatus.DELIVERED)
            .mapToDouble(order -> order.getItems()
                    .stream().map(item -> item.getPrice()*item.getQuantity())
                    .mapToDouble(Double::doubleValue).sum()).average().orElse(0.0);
    }

    //Customers who have more than 5 orders
    public static List<Customer> getCustomersWithMoreFiveOrders(List<Order>  orders) {
        return orders.stream()
                .filter(order -> order.getItems().size() > 5)
                .map(Order::getCustomer)
                .toList();
    }

}
