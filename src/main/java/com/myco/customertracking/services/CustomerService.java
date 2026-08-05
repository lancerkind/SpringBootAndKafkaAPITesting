package com.myco.customertracking.services;

import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class CustomerService {

    private final StreamBridge streamBridge;

    public CustomerService(StreamBridge streamBridge) {
        this.streamBridge = streamBridge;
    }

    public void createCustomer(String id, String name) {
        Map<String, String> event = new HashMap<>();
        event.put("customerId", id);
        event.put("name", name);
        streamBridge.send("customerCreated-out-0", event);
    }
}
