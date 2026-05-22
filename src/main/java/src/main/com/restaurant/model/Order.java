package src.main.com.restaurant.model;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class Order {
    public enum OrderStatus{
        PENDING, PREPARING, DELIVERED, CANCELLED
    }
    private int orderId;
    private String customerName;
    private Map<MenuItem, Integer> items;
    private OrderStatus status;
    public Order(int orderId, String customerName){
        this.items = new HashMap<>();
        this.orderId =  orderId;
        this.customerName = customerName;
        this.status = Order.OrderStatus.PENDING;
    }

    public int orderId(){
        return this.orderId;
    }
    public String customerName(){
        return this.customerName;
    }
    public Map<MenuItem, Integer> items(){
        return this.items;
    }
    public OrderStatus status(){
        return this.status;
    }
    public void updateStatus(OrderStatus status){
        this.status = status;
    }
    public int totalPrice(Map<MenuItem, Integer> items){
        int total = 0;
        for (Integer price : items.values()){
            total += price;
        }
        return total;
    }
    @Override
    public String toString(){
        return orderId() + "items" + items;
    }

}
