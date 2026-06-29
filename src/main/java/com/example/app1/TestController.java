package com.example.app1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/")
    public String home() {
        return "Hello from App1";
    }

    @GetMapping("/health")
    public String health() {
        return "APP1 UP";
    }
}