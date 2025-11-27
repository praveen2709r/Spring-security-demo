package com.example.demo.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("hello-api")
public class HelloController {
    @GetMapping("Hello")
    public String getMessage(){
        return "Hello! World";
    }

}
