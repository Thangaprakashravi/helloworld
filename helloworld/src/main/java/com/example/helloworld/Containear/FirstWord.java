package com.example.helloworld.Containear;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FirstWord {

    @GetMapping("/hello")
    public String hello() {
        return "Hello World";
    }

    @GetMapping("/page")
    public String page() {
        return "Page 1";
    }
}
