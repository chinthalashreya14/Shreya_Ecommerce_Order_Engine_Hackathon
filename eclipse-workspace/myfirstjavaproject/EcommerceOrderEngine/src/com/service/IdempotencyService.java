
package com.service;

import java.util.*;

public class IdempotencyService {

    private Set<String> ids = new HashSet<>();

    public boolean isDuplicate(String id) {
        if (ids.contains(id)) return true;
        ids.add(id);
        return false;
    }
}
