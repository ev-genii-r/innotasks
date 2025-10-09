package com.innowise.evgenii;

import com.innowise.evgenii.entities.*;
import com.innowise.evgenii.logic.OrderCreatorRandomly;
import com.innowise.evgenii.logic.OrdersAnalyst;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        int count = 5;
        List<Order> orders = OrderCreatorRandomly.create(count);
        System.out.println("Создано " + orders.size() + " заказов:");
        for (int i = 0; i < count; i++) {
            Order order = orders.get(i);
            System.out.println(order.toString());
            System.out.println("###########################################################################");
        }

        //System.out.println(OrdersAnalyst.getUniqueCities(orders));
        //System.out.println(OrdersAnalyst.getTotalIncome(orders));
        //System.out.println(OrdersAnalyst.getMostPopularProduct(orders));
        //System.out.println(OrdersAnalyst.getAverageCheckForDeliveredOrders(orders));
        System.out.println(OrdersAnalyst.getCustomersWithMoreFiveOrders(orders));

    }

}