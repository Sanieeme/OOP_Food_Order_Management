package com.restaurant;

import com.restaurant.model.*;
import com.restaurant.service.RestaurantService;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class RestaurantServiceTest {

    @Test
    void testPlaceOrderReducesStock() {
        RestaurantService service = new RestaurantService();

        MenuItem burger = new MenuItem("Burger", 50, 10);
        service.addMenuItem(burger);

        Map<String, Integer> orderItems = new HashMap<>();
        orderItems.put("Burger", 2);

        Order order = service.placeOrder("Alex", orderItems);

        assertEquals(8, service.getMenuItem("Burger").stock());
        assertEquals(OrderStatus.PENDING, order.status());
    }

    @Test
    void testPlaceOrderInsufficientStockThrows() {
        RestaurantService service = new RestaurantService();

        MenuItem burger = new MenuItem("Burger", 50, 1);
        service.addMenuItem(burger);

        Map<String, Integer> orderItems = new HashMap<>();
        orderItems.put("Burger", 5);

        assertThrows(IllegalArgumentException.class, () -> {
            service.placeOrder("Alex", orderItems);
        });
    }

    @Test
    void testProcessOrderFlow() {
        RestaurantService service = new RestaurantService();

        MenuItem burger = new MenuItem("Burger", 50, 10);
        service.addMenuItem(burger);

        Map<String, Integer> orderItems = new HashMap<>();
        orderItems.put("Burger", 1);

        service.placeOrder("Alex", orderItems);

        Order processed = service.processNextOrder();

        assertEquals(OrderStatus.DELIVERED, processed.status());
    }

    @Test
    void testCancelOrder() {
        RestaurantService service = new RestaurantService();

        MenuItem burger = new MenuItem("Burger", 50, 10);
        service.addMenuItem(burger);

        Map<String, Integer> orderItems = new HashMap<>();
        orderItems.put("Burger", 1);

        Order order = service.placeOrder("Alex", orderItems);

        service.cancelOrder(order.orderId());

        assertEquals(OrderStatus.CANCELLED, order.status());
    }

    @Test
    void testCannotCancelDeliveredOrder() {
        RestaurantService service = new RestaurantService();

        MenuItem burger = new MenuItem("Burger", 50, 10);
        service.addMenuItem(burger);

        Map<String, Integer> orderItems = new HashMap<>();
        orderItems.put("Burger", 1);

        Order order = service.placeOrder("Alex", orderItems);

        service.processNextOrder(); // delivered

        assertThrows(IllegalStateException.class, () -> {
            service.cancelOrder(order.orderId());
        });
    }
}