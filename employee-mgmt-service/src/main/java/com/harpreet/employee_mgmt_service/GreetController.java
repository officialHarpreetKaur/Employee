package com.harpreet.employee_mgmt_service;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GreetController {
    @GetMapping("/greet")
    public String greet() {
        return "Hello, welcome to the Employee Management Service!";
    }
}
