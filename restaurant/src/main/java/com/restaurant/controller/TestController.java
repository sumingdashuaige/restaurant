package com.restaurant.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@CrossOrigin(origins = "http://localhost:5173") // 允许前端访问
@RestController
public class TestController {

    @GetMapping("/test")
    public String test() {
        return "Backend OK";
    }
}
