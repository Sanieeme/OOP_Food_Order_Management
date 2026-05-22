package com.restaurant;

import com.restaurant.model.*;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class OrderTest {

    @Test
    void testOrderCreation() {
        Map<MenuItem, Integer> items = new HashMap<>();
        MenuItem burger = new MenuItem("Burger", 50, 10);
        items.put(burger, 2);

        Order order = new Order(1, "Alex", items);

        assertEquals(1, order.orderId());
        assertEquals("Alex", order.customerName());
        assertEquals(OrderStatus.PENDING, order.status());
    }

    @Test
    void testStatusUpdate() {
        Map<MenuItem, Integer> items = new HashMap<>();
        MenuItem burger = new MenuItem("Burger", 50, 10);
        items.put(burger, 1);

        Order order = new Order(1, "Alex", items);

        order.updateStatus(OrderStatus.DELIVERED);

        assertEquals(OrderStatus.DELIVERED, order.status());
    }

    @Test
    void testTotalPrice() {
        MenuItem burger = new MenuItem("Burger", 50, 10);
        MenuItem fries = new MenuItem("Fries", 20, 10);

        Map<MenuItem, Integer> items = new HashMap<>();
        items.put(burger, 2);
        items.put(fries, 1);

        Order order = new Order(1, "Alex", items);

        assertEquals(120, order.totalPrice());
    }
}