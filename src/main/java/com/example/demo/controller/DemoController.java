package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.PostConstruct;

import org.springframework.context.annotation.Bean;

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

@Component 
class DBConfig {
    // Database configuration code here
    @Autowired 
    User user;

    @Autowired 
    Product product;

    DBConfig() {
        //this.user = user;
        //this.product = product;
        //System.out.println("DBConfig initialized with User: " + user + " and Product: " + product);

        System.out.println("DBConfig initialized with User");
    }

    @PostConstruct 
    public void init() {
        System.out.println("DBConfig PostConstruct method called");
        System.out.println("User: " + user.name);
        System.out.println("Product: " + product.productName);
    }
    
}

@Component 
 class User {
    // Component code here
     String name;
     int age;
    User(){
        name = "aryan user";
        age = 20;
        System.out.println("User created: " + name + ", Age: " + age);
    }

    User(String name, int age) {
        this.name = name;
        this.age = age;
        System.out.println("User created: " + name + ", Age: " + age);
    }
}


 @Component
 class Product {
    // Component code here
     String productName;
    private double price;
    
    Product() {
        productName = "Sample Product"; price = 99.99;
        System.out.println("Product created default : " + productName + ", Price: " + price);
    }
    Product(String productName, double price) {
        this.productName = productName;
        this.price = price;
        System.out.println("Product created: " + productName + ", Price: " + price);
    }
}