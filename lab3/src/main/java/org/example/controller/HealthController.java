package org.example.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class HealthController {

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of(
            "status", "ok",
            "application", "lab3 spring events demo",
            "version", "1.0"
        );
    }

    @GetMapping("/info")
    public Map<String, String> info() {
        return Map.of(
            "description", "демонстрация spring events, postgresql и rest api",
            "features", "события, аудит, уведомления, crud операции"
        );
    }
}
