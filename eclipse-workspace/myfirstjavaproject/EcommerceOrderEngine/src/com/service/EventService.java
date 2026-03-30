
package com.service;

import java.util.*;

public class EventService {

    private Queue<String> events = new LinkedList<>();

    public void publish(String e) {
        events.add(e);
    }

    public void process() {
        while (!events.isEmpty()) {
            System.out.println("Event: " + events.poll());
        }
    }
}
