package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/api/")
public class DemoController {
    @GetMapping("/users")
    public String getUsers(@RequestParam String name){
        return "user name : " + name;
    }

    @GetMapping("/products")
    public String getProducts(){
        return "product name : vvvv";    
    }
}
