package org.example.phonepaybackend.controller;

import org.example.phonepaybackend.model.User;
import org.example.phonepaybackend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public User register(@RequestBody User user){

        return userService.register(user);
    }
}