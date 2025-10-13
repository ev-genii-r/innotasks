package com.innowise.evgenii.entities;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class OrderItem {
    private String productName;
    private int quantity;
    private double price;
    private Category category;
}
