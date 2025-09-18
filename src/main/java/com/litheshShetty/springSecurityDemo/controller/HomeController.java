package com.litheshShetty.springSecurityDemo.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/welcome")
    public String greet(HttpServletRequest request){
        return "Welcome to Security Demo "+request.getSession().getId();
    }
}
