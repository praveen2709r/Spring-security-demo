package com.application.Security.Sample_Security_Implementation.Controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class WebController {
    @GetMapping("hello")
    public String getHello(){
        return "Hello World!";
    }
    @GetMapping("confidential")
    @PreAuthorize("hasRole('ADMIN')")
    public String getConfidential(){
        return "This is secured page";
    }
}
