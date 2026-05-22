package src.main.com.restaurant.model;

public class MenuItem {
    private String name;
    private double price;
    private int stock;

    public MenuItem(String name, double price, int stock){
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public String name(){
        return this.name;
    }
    public double price(){
        return this.price;
    }
    public int stock(){
        return this.stock;
    }
    public void reduceStock(int amount){
        if (amount <= 0 || amount > stock){
            throw new IllegalArgumentException();
        }
        this.stock = amount;
    }
    @Override
    public String toString(){
        return name + ":" + price + ":" + stock;
    }
}
