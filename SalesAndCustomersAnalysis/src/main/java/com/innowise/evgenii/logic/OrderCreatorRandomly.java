package com.innowise.evgenii.logic;

import com.innowise.evgenii.entities.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class OrderCreatorRandomly {
    public static List<Order> create(int count){

        List<Order> orders = new ArrayList<>();

        for (int i = 0; i < count; i++) {
            Order order = createOrder(i);
            orders.add(order);
        }

        return orders;
    }

    private static Order createOrder(int orderNumber) {
        Random random = new Random();

        String orderId = "ORD" + String.format("%03d", orderNumber);

        LocalDateTime orderDate = LocalDateTime.now().minusDays(random.nextInt(365) + 1);

        Customer customer = createCustomer(random, orderNumber);

        List<OrderItem> items = createOrderItems(random, random.nextInt(10) + 1);

        OrderStatus[] statuses = OrderStatus.values();
        OrderStatus status = statuses[random.nextInt(statuses.length)];

        return new Order(orderId, orderDate, customer, items, status);
    }

    private static Customer createCustomer(Random random, int customerNumber) {
        String customerId = "CUST" + String.format("%03d", customerNumber);
        String name = "Клиент " + customerNumber;
        String email = "client" + customerNumber + "@example.com";
        LocalDateTime registeredAt = LocalDateTime.now().minusDays(random.nextInt(730) + 1);
        int age = random.nextInt(50) + 18;
        String[] cities = {"Москва", "Санкт-Петербург", "Новосибирск", "Екатеринбург", "Казань",
                "Нижний Новгород", "Челябинск", "Самара", "Омск", "Ростов-на-Дону",
                "Уфа", "Красноярск", "Воронеж", "Пермь", "Волгоград",
                "Краснодар", "Саратов", "Тюмень", "Тольятти", "Ижевск",
                "Барнаул", "Ульяновск", "Иркутск", "Хабаровск", "Ярославль",
                "Владивосток", "Махачкала", "Томск", "Оренбург", "Кемерово"};
        String city = cities[random.nextInt(cities.length)];

        return new Customer(customerId, name, email, registeredAt, age, city);
    }

    private static List<OrderItem> createOrderItems(Random random, int count) {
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
            Category category = categories[random.nextInt(categories.length)];
            String productName = products[category.ordinal()][random.nextInt(5)];
            int quantity = random.nextInt(5) + 1;
            double price = Math.round((random.nextInt(1000) + 10) + random.nextDouble() * 100.0) / 100.0;

            items.add(new OrderItem(productName, quantity, price, category));
        }

        return items;
    }
}
