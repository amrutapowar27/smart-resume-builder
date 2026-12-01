package com.example.resume.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/secure/test")
    public String secureEndpoint() {
        return "You accessed secured endpoint!";
    }
}