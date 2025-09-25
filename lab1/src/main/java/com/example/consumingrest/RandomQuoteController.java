package com.example.consumingrest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class RandomQuoteController {
    @GetMapping("/random")
    public Quote getRandomQuote() {
        // Здесь можно реализовать генерацию случайной цитаты
        Value value = new Value(1L, "Это случайная цитата");
        return new Quote("success", value);
    }
}