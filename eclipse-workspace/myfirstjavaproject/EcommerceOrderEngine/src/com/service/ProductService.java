
package com.service;

import com.model.Product;
import java.util.*;

public class ProductService {
    private Map<Integer, Product> productMap = new HashMap<>();

    public void addProduct(Product p) {
        if (productMap.containsKey(p.id)) {
            System.out.println(" Product ID exists");
            return;
        }
        if (p.stock < 0) {
            System.out.println(" Invalid stock");
            return;
        }
        productMap.put(p.id, p);
        System.out.println("Product added");
    }

    public void viewProducts() {
        for (Product p : productMap.values()) {
            System.out.println(p.id + " " + p.name + " ₹" + p.price + " Stock:" + p.stock);
        }
    }

    public Product getProduct(int id) {
        return productMap.get(id);
    }
}
