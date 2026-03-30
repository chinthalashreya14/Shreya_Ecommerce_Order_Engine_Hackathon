
package com.service;

public class DiscountService {

    public int applyDiscount(int total, int qty, String coupon) {
        int discount = 0;

        if (total > 1000) discount += total * 0.10;
        if (qty > 3) discount += total * 0.05;

        if ("SAVE10".equals(coupon)) discount += total * 0.10;
        if ("FLAT200".equals(coupon)) discount += 200;

        return total - discount;
    }
}
