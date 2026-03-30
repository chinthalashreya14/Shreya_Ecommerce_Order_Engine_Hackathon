
package com.service;

import java.util.*;

public class ReservationService {

    private Map<Integer, Long> map = new HashMap<>();

    public void reserve(int id) {
        map.put(id, System.currentTimeMillis());
    }

    public void clearExpired() {
        long now = System.currentTimeMillis();
        map.entrySet().removeIf(e -> now - e.getValue() > 60000);
    }
}
