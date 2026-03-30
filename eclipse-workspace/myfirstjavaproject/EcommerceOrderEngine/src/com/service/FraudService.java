
package com.service;

import java.util.*;

public class FraudService {

    private Map<Integer, List<Long>> data = new HashMap<>();

    public boolean check(int userId) {
        long now = System.currentTimeMillis();

        data.putIfAbsent(userId, new ArrayList<>());
        List<Long> list = data.get(userId);

        list.add(now);
        list.removeIf(t -> now - t > 60000);

        return list.size() >= 3;
    }
}
