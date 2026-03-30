package com.model;



import java.util.List;

public class Order {
    public int id;
    public List<CartItem> items;
    public int total;
    public String status;

    public Order(int id, List<CartItem> items, int total) {
        this.id = id;
        this.items = items;
        this.total = total;
        this.status = "CREATED";
    }
}
