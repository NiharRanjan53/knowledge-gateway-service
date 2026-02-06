package com.enterprise.ai.knowledge_gateway_service;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
public class HealthController {
    @GetMapping("/health")
    public String checkHealth() {
        return "Knowledge Gateway Service is Up and Running!";
    }
}
