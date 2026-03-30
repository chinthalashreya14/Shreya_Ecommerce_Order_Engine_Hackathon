
package com.service;

import java.util.Random;

public class PaymentService {
    public boolean processPayment(int amount) {
        return new Random().nextBoolean();
    }
}
