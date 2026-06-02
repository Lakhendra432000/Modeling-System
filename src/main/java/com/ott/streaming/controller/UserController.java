package com.ott.streaming.controller;

import com.ott.streaming.model.User;
import com.ott.streaming.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user/v1")

public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/add")
    public  String createUSer(@RequestBody User user){
        userService.addUser(user);
        return "user added successfully";

    }

}
