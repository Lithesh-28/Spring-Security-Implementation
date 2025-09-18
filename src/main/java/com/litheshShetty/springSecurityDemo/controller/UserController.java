package com.litheshShetty.springSecurityDemo.controller;

import com.litheshShetty.springSecurityDemo.entity.Users;
import com.litheshShetty.springSecurityDemo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public Users register(@RequestBody Users user){
        return userService.register(user);
    }

    @GetMapping("/students")
    public List<Users> getAll(){
        return userService.getAll();
    }

    @PostMapping("/logins")
    public String login(@RequestBody Users user){
        System.out.println(user);
        return userService.verify(user);
    }
}
