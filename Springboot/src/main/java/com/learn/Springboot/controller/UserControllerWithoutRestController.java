package com.learn.springboot.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@Controller
public class UserControllerWithoutRestController {

    @GetMapping("/test2")
    public String Test(){
        return "testingg";
    }

    @ResponseBody
    @GetMapping("/test3")
    public String Test2(){
        return "testingg";
    }
}
