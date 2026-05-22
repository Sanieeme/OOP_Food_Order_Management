package src.main.com.restaurant.service;

import src.main.com.restaurant.model.MenuItem;
import src.main.com.restaurant.model.Order;

import java.util.*;

public class RestaurantService {
    private Map<String, MenuItem> menu;
    private List<Order> order;
    private int orderCounter;

    public  RestaurantService(){
        this.order = new ArrayList<>();
        this.menu = new HashMap<>();
        this.orderCounter = 0;
    }
    public void addMenuItem(MenuItem item){
        menu.put(item.name(), item);
    }
    public MenuItem getMenuItem(String name){
        return menu.getOrDefault(name, null);
    }
    public Map<String, MenuItem> getAllMenuItems(){
        return Collections.unmodifiableMap(menu);
    }
    public Order placeOrder(String customer, Map<String, Integer> menu){
        Map<MenuItem, Integer> orderItems = new HashMap<>();

        for (Map.Entry<String, Integer> entry : menu.entrySet()) {

            String itemName = entry.getKey();
            int quantity = entry.getValue();

            MenuItem item = getMenuItem(itemName);

            if (item == null) {
                throw new IllegalArgumentException("Menu item not found");
            }

            if (quantity > item.stock()) {
                throw new IllegalArgumentException("Not enough stock");
            }

            item.reduceStock(quantity);

            orderItems.put(item, quantity);
        }

        Order order = new Order(++orderCounter, customer, orderItems);

        orders.add(order);

        return order;
}
