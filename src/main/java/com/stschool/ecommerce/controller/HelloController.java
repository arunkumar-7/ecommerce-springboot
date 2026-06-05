package com.stschool.ecommerce.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/hello")
public class HelloController {
    //GET POST PUT DELETE

    //request handler method
    //http://localhost:8080/api/v1/hello

    @GetMapping
    public String getHello() {
        return "Hello World! Get request from HelloController.";
    }

    @PostMapping
    public String postHello() {
        return "Hello World! Post request from HelloController.";
    }
    @PutMapping
    public String putHello() {
        return "Hello World! Put request from HelloController.";
    }
    @DeleteMapping
    public String deleteHello() {
        return "Hello World! Delete request from HelloController.";
    }
}
