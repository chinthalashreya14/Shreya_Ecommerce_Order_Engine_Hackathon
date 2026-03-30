package com.main;

import com.model.*;
import com.service.*;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ProductService ps = new ProductService();
        CartService cs = new CartService();
        OrderService os = new OrderService();
        PaymentService pay = new PaymentService();

        User user = new User(1, "Shreya");

        while (true) {

            System.out.println("\n====== MENU ======");
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Add to Cart");
            System.out.println("4. View Cart");
            System.out.println("5. Place Order");
            System.out.println("6. View Orders");
            System.out.println("0. Exit");

            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            switch (ch) {

                case 1:
                    System.out.print("Enter Product ID: ");
                    int id = sc.nextInt();

                    System.out.print("Enter Product Name: ");
                    String name = sc.next();

                    System.out.print("Enter Price: ");
                    int price = sc.nextInt();

                    System.out.print("Enter Stock: ");
                    int stock = sc.nextInt();

                    ps.addProduct(new Product(id, name, price, stock));
                    break;

                case 2:
                    ps.viewProducts();
                    break;

                case 3:
                    System.out.print("Enter Product ID: ");
                    int pid = sc.nextInt();

                    System.out.print("Enter Quantity: ");
                    int qty = sc.nextInt();

                    Product p = ps.getProduct(pid);
                    cs.addToCart(user, p, qty);
                    break;

                case 4:
                    cs.viewCart(user);
                    break;

                case 5:
                    os.placeOrder(user, cs, pay);
                    break;

                case 6:
                    os.viewOrders();
                    break;

                case 0:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}