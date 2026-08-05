package com.myco.customertracking.controllers;

import com.myco.customertracking.services.CustomerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping("/{id}")
    public ResponseEntity<Map<String, String>> createCustomer(@PathVariable String id, @RequestBody Map<String, String> body) {
        String name = body.get("name");
        customerService.createCustomer(id, name);

        Map<String, String> response = new HashMap<>();
        response.put("id", id);
        response.put("message", "Customer " + id + " created");

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
