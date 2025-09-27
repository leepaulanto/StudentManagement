package com.iplus.studentManagement.controller;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import com.iplus.studentManagement.entity.User;
import com.iplus.studentManagement.service.UserService;

@Controller

public class UserController {
    @Autowired
    private UserService userService;
 
    @GetMapping("/")
    public String showHomePage() {
        return "index";
    }
    
    
    @GetMapping("/signup")
    public String signup() {
        return "signup";
    }

    @PostMapping("/register")
    public String register(User user) {
        userService.save(user);
        return "redirect:/login";
    }
    
    @GetMapping("/login")
    public String login() {
        return "login";
    }
}
