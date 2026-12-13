package com.learn.springboot.controller;

import com.learn.springboot.model.UserEntity;
import com.learn.springboot.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class UserController {

    @Autowired
    UserService userService;

    @GetMapping("/test")
    public String test(){
        return "test";
    }

    @GetMapping("/user")
    public List<UserEntity> getUser(){
        return userService.findAll();
    }

    @GetMapping("/user/{name}")
    public List<UserEntity> getUser(@PathVariable String name){
        return userService.findByName(name);
    }

    @PostMapping("/user")
    public UserEntity user(@RequestBody UserEntity user){
        userService.saveUser(user);
        return user;
    }
}
