
package com.service;

import com.model.*;
import java.util.*;

public class CartService {

    private Map<Integer, List<CartItem>> userCarts = new HashMap<>();

    public void addToCart(User user, Product p, int qty) {
        if (p == null || p.stock < qty) {
            System.out.println(" Cannot add");
            return;
        }

        userCarts.putIfAbsent(user.id, new ArrayList<>());
        List<CartItem> cart = userCarts.get(user.id);

        for (CartItem c : cart) {
            if (c.product.id == p.id) {
                c.quantity += qty;
                return;
            }
        }

        cart.add(new CartItem(p, qty));
    }

    public void viewCart(User user) {
        List<CartItem> cart = userCarts.get(user.id);
        if (cart == null) {
            System.out.println("Cart empty");
            return;
        }

        int total = 0;
        for (CartItem c : cart) {
            System.out.println(c.product.name + " x " + c.quantity);
            total += c.product.price * c.quantity;
        }
        System.out.println("Total: " + total);
    }

    public List<CartItem> getCart(User user) {
        return userCarts.getOrDefault(user.id, new ArrayList<>());
    }

    public void clearCart(User user) {
        userCarts.remove(user.id);
    }
}
