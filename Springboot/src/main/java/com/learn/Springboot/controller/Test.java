package com.learn.springboot.controller;

import com.learn.springboot.model.User;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class Test {

    List<User> users =  new ArrayList<>();

    @GetMapping("/test")
    public String test(){
        return "test";
    }

    @GetMapping("/user")
    public List<User> getUser(){
        return users;
    }

    @GetMapping("/user/{name}")
    public User getUser(@PathVariable String name){
        for(User user:users){
            if(user.getName().equalsIgnoreCase(name)){
                return user;
            }
        }
        return null;
    }

    @PostMapping("/user")
    public User user(@RequestBody User user){
        users.add(user);
        return user;
    }
}
