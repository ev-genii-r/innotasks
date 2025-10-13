package com.innowise.evgenii.logic;

import com.innowise.evgenii.entities.*;
import com.innowise.evgenii.logic.OrdersAnalyst;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class OrderAnalystTest {

    private List<Order> orders;

    @BeforeEach
    public void setUp() {

        orders = new ArrayList<>();
        int count = 5;

        for (int i = 0; i < count; i++) {
            Order order = createOrder(i);
            orders.add(order);
        }

        System.out.println(orders);
    }

    @Test
    public void getUniqueCitiesTest(){
        List<String> cities = new ArrayList<>();
        for (Order order : orders) {
            cities.add(order.getCustomer().getCity());
        }
        cities.sort(null);
        assertEquals(cities, OrdersAnalyst.getUniqueCities(orders));
    }

    @Test
    public void getUniqueCitiesTest2(){
        for (Order order : orders) {
            order.getCustomer().setCity("Москва");
        }
        List<String> cities = new ArrayList<>();
        cities.add("Москва");
        assertEquals(cities, OrdersAnalyst.getUniqueCities(orders));
    }

    @Test
    public void getUniqueCitiesEmptyTest(){
        List<Order> emptyOrders = new  ArrayList<>();
        assertEquals(new ArrayList<>(), OrdersAnalyst.getUniqueCities(emptyOrders));
    }

    @Test
    public void getTotalIncomeTest(){
        double totalIncome = 324.0;
        assertEquals(totalIncome, OrdersAnalyst.getTotalIncome(orders));
    }

    @Test
    public void getTotalIncomeEmptyTest(){
        List<Order> emptyOrders = new  ArrayList<>();
        double totalIncome = 0.0;
        assertEquals(totalIncome, OrdersAnalyst.getTotalIncome(emptyOrders));
    }

    @Test
    public void getMostPopularProductTest(){
        orders.get(3).getItems().get(3).setProductName("Пудра");
        String popularProduct = "Пудра";
        assertEquals(popularProduct, OrdersAnalyst.getMostPopularProduct(orders));
    }

    @Test
    public void getMostPopularProductEmptyTest(){
        List<Order> emptyOrders = new  ArrayList<>();
        assertEquals("none",  OrdersAnalyst.getMostPopularProduct(emptyOrders));
    }

    @Test
    public void getAverageCheckForDeliveredOrdersTest(){
        double averageCheck = 324.0;
        assertEquals(averageCheck, OrdersAnalyst.getAverageCheckForDeliveredOrders(orders));
    }

    @Test
    public void getAverageCheckForDeliveredOrdersEmptyTest(){
        List<Order> emptyOrders = new  ArrayList<>();
        double averageCheckEmpty = 0.0;
        assertEquals(averageCheckEmpty, OrdersAnalyst.getAverageCheckForDeliveredOrders(emptyOrders));
    }

    @Test
    public void getCustomersWithMoreFiveOrdersTest(){
        List<Customer> customersWithMoreFiveOrders = new  ArrayList<>();
        customersWithMoreFiveOrders.add(orders.get(3).getCustomer());
        customersWithMoreFiveOrders.add(orders.get(4).getCustomer());
        assertEquals(customersWithMoreFiveOrders, OrdersAnalyst.getCustomersWithMoreFiveOrders(orders));
    }

    @Test
    public void getCustomersWithMoreFiveOrdersEmptyTest(){
        List<Customer> customersWithMoreFiveOrdersEmpty = new  ArrayList<>();
        List<Order> emptyOrders = new  ArrayList<>();
        assertEquals(customersWithMoreFiveOrdersEmpty, OrdersAnalyst.getCustomersWithMoreFiveOrders(emptyOrders));
    }

    private static Order createOrder(int orderNumber) {

        String orderId = "ORD" + String.format("%03d", orderNumber);

        LocalDateTime orderDate = LocalDateTime.now().minusDays(orderNumber * 365L);

        Customer customer = createCustomer(orderNumber);

        List<OrderItem> items = createOrderItems(orderNumber * 2);

        OrderStatus[] statuses = OrderStatus.values();
        OrderStatus status = statuses[orderNumber];

        return new Order(orderId, orderDate, customer, items, status);
    }

    private static Customer createCustomer(int customerNumber) {
        String customerId = "CUST" + String.format("%03d", customerNumber);
        String name = "Клиент " + customerNumber;
        String email = "client" + customerNumber + "@example.com";
        LocalDateTime registeredAt = LocalDateTime.now().minusDays(customerNumber * 100L);
        int age = customerNumber * 2 + 18;
        String[] cities = {"Москва", "Санкт-Петербург", "Новосибирск", "Екатеринбург", "Казань"};
        String city = cities[customerNumber];

        return new Customer(customerId, name, email, registeredAt, age, city);
    }

    private static List<OrderItem> createOrderItems(int count) {
        List<OrderItem> items = new ArrayList<>();
        Category[] categories = Category.values();
        String[][] products = {
                {
                        "iPhone 14", "Samsung Galaxy S23", "MacBook Pro", "iPad Air", "Apple Watch",
                        "Sony WH-1000XM4", "Dyson V11", "PlayStation 5", "Xbox Series X", "Nintendo Switch",
                        "Canon EOS R6", "Bose QuietComfort", "GoPro Hero 11", "Kindle Paperwhite", "DJI Mini 3",
                        "LG OLED TV", "Samsung QLED TV", "iPad Pro", "AirPods Pro", "Microsoft Surface"
                },
                // CLOTHING
                {
                        "Футболка", "Джинсы", "Платье", "Куртка", "Рубашка",
                        "Свитер", "Юбка", "Брюки", "Пиджак", "Толстовка",
                        "Шорты", "Пальто", "Блузка", "Кардиган", "Жилет",
                        "Костюм", "Плащ", "Бомбер", "Худи", "Лонгслив"
                },
                // BOOKS
                {
                        "Война и мир", "1984", "Гарри Поттер", "Мастер и Маргарита", "Преступление и наказание",
                        "Три товарища", "Маленький принц", "Анна Каренина", "Сто лет одиночества", "Улисс",
                        "Лолита", "Властелин колец", "Гордость и предубеждение", "Над пропастью во ржи", "Атлант расправил плечи",
                        "Тёмные начала", "Американские боги", "Код да Винчи", "Шантарам", "Портрет Дориана Грея"
                },
                // HOME
                {
                        "Диван", "Стол", "Стул", "Шкаф", "Кровать",
                        "Комод", "Тумба", "Полка", "Кресло", "Пуфик",
                        "Стеллаж", "Вешалка", "Зеркало", "Журнальный стол", "Буфет",
                        "Консоль", "Банкетка", "Витрина", "Этажерка", "Камин"
                },
                // BEAUTY
                {
                        "Шампунь", "Крем для лица", "Помада", "Тушь для ресниц", "Духи",
                        "Тональный крем", "Тени для век", "Пудра", "Румяна", "Хайлайтер",
                        "Консилер", "Бальзам для губ", "Гель для душа", "Сыворотка для лица", "Маска для волос",
                        "Лак для ногтей", "Дезодорант", "Масло для тела", "Скраб", "Эссенция"
                },
                // TOYS
                {
                        "Конструктор", "Кукла", "Машинка", "Пазл", "Мягкая игрушка",
                        "Набор Лего", "Радиоуправляемый вертолет", "Железная дорога", "Настольная игра", "Спортивный набор",
                        "Интерактивный робот", "Набор для творчества", "Игровая приставка", "Самокат", "Велосипед",
                        "Кукольный домик", "Набор ученого", "Воздушный змей", "Игровой набор", "Развивающая игрушка"
                }
        };

        for (int i = 0; i < count; i++) {
            Category category = categories[count / 2];
            String productName = products[category.ordinal()][count / 2 + i];
            double price = (double) (count * 4) / 3 + 1;

            items.add(new OrderItem(productName, count, price, category));
        }

        return items;
    }

}
