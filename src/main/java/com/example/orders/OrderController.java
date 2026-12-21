package com.example.orders;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {

    private static final Logger logger = LogManager.getLogger(OrderController.class);

    @GetMapping("/orders")
    public String getOrders(@RequestParam(defaultValue = "guest") String user) {
        logger.info("Received orders request for user={}", user);
        return "Orders for " + user;
    }
}
