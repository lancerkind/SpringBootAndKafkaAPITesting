package com.myco.customertracking.controllers;

import com.intuit.karate.junit5.Karate;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class CustomerTrackerTestRunner {

    @LocalServerPort
    private int port;

    @Karate.Test
    Karate testCustomer() {
        System.setProperty("server.port", String.valueOf(port));
        return Karate.run("customer-tracking").relativeTo(getClass());
    }
}
