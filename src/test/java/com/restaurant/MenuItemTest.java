package com.restaurant;

import com.restaurant.model.MenuItem;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MenuItemTest {

    @Test
    void testCreation() {
        MenuItem item = new MenuItem("Burger", 50, 10);

        assertEquals("Burger", item.name());
        assertEquals(50, item.price());
        assertEquals(10, item.stock());
    }

    @Test
    void testReduceStock() {
        MenuItem item = new MenuItem("Fries", 20, 10);

        item.reduceStock(3);

        assertEquals(7, item.stock());
    }

    @Test
    void testReduceStockTooMuchThrows() {
        MenuItem item = new MenuItem("Pizza", 100, 2);

        assertThrows(IllegalArgumentException.class, () -> {
            item.reduceStock(5);
        });
    }

    @Test
    void testReduceInvalidThrows() {
        MenuItem item = new MenuItem("Pizza", 100, 5);

        assertThrows(IllegalArgumentException.class, () -> {
            item.reduceStock(0);
        });
    }
}