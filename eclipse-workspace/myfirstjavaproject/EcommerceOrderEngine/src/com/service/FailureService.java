
package com.service;

import java.util.Random;

public class FailureService {
    public boolean fail() {
        return new Random().nextInt(5) == 0;
    }
}
