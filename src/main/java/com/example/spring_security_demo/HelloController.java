package com.example.spring_security_demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class HelloController {

    @GetMapping("/public")
    public String publicEndpoint() {
        return "This is a public endpoint.";
    }

    @GetMapping("/user")
    public String userEndpoint() {
        return "Welcome USER! You have user access.";
    }

    @GetMapping("/admin")
    public String adminEndpoint() {
        return "Welcome ADMIN! You have administrator access.";
    }
}
