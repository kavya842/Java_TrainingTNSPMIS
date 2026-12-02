package com.example.HelloKavya.Controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController     //It tells Spring Boot that this class handles REST API requests.
public class HelloController {

    @GetMapping("/Hello")
    public String hello(){
        return "Hello, I'm Kavya Vankayalapati";
    }
}
