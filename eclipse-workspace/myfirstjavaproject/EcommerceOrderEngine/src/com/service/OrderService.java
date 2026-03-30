
package com.service;

import com.model.*;
import java.util.*;

public class OrderService {

    private List<Order> orders = new ArrayList<>();
    private int orderId = 1;

    public void placeOrder(User user, CartService cs, PaymentService ps) {

        List<CartItem> cart = cs.getCart(user);
        if (cart.isEmpty()) {
            System.out.println("Cart empty");
            return;
        }

        int total = 0;

        synchronized (this) {
            for (CartItem c : cart) {
                if (c.product.stock < c.quantity) {
                    System.out.println("Stock issue");
                    return;
                }
            }

            for (CartItem c : cart) {
                c.product.stock -= c.quantity;
            }
        }

        for (CartItem c : cart) {
            total += c.product.price * c.quantity;
        }

        Order o = new Order(orderId++, cart, total);

        if (ps.processPayment(total)) {
            o.status = "PAID";
            orders.add(o);
            cs.clearCart(user);
            System.out.println("Order success");
        } else {
            for (CartItem c : cart) {
                c.product.stock += c.quantity;
            }
            System.out.println("Payment failed");
        }
    }

    public void viewOrders() {
        for (Order o : orders) {
            System.out.println(o.id + " " + o.status);
        }
    }
}
