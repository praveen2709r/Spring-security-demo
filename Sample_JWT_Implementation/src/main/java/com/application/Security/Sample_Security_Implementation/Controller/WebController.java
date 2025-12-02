package com.application.Security.Sample_Security_Implementation.Controller;

import com.application.Security.Sample_Security_Implementation.Entity.User;
import com.application.Security.Sample_Security_Implementation.Service.UserService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class WebController {
    private final UserService userService;

    public WebController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("hello")
    public String getHello(){
        return "Hello World!";
    }
    @GetMapping("confidential")
    public String getConfidential(){
        return "This is secured page";
    }

    @PostMapping("/register")
    public String register(@RequestBody User user){
        userService.save(user);
        return "Registered";
    }

}
