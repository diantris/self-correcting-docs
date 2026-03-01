package com.wroqet.coder.api;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
public class Health {

    @GetMapping("/health")
    public HealthResponse health() {
        return new HealthResponse("Service is running", "coder-service");
    }

    // DTOs
    @Getter
    @AllArgsConstructor
    public static class HealthResponse {
        private String status;
        private String service;
    }

}


