package com.gvc.devotees.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DevoteesController {

    @GetMapping("sayHk")
    public String sayHello() {
        return "Hare Krishna!!!";
    }
}
