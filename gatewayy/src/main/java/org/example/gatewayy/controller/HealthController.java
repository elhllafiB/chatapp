package org.example.gatewayy.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {


    @GetMapping("/health")
    public String health() {
        return "Gateway is running on port 8888";
    }

    @GetMapping("/")
    public String home() {
        return "Welcome to API Gateway";
    }
}
