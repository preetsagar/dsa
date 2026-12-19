package com.learn.springboot.controller;

import com.learn.springboot.DTO.UserRequestDTO;
import com.learn.springboot.DTO.UserResponseDTO;
import com.learn.springboot.model.UserEntity;
import com.learn.springboot.service.UserService;
import org.springframework.beans.PropertyEditorRegistry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.DataBinder;
import org.springframework.web.bind.annotation.*;

import java.beans.PropertyEditorSupport;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/test")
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


    @PostMapping("/testRequestBody")
    public UserResponseDTO testRequestBody(@RequestBody UserRequestDTO user){
        UserResponseDTO userResponseDTO = new UserResponseDTO();
        userResponseDTO.setFirstName(user.getFirstName());
        userResponseDTO.setLastName(user.getLastName());
        userResponseDTO.setEmail(user.getEmail());

        return  userResponseDTO;

    }


    class FirstNamePropertyEditor extends PropertyEditorSupport {
        @Override
        public void setAsText(String text) throws IllegalArgumentException {
            setValue(text.toUpperCase());
        }
    }

    @InitBinder("firstname")
    private void initBinder(DataBinder binder){
        binder.registerCustomEditor(String.class, new FirstNamePropertyEditor());
    }

    @GetMapping("/testRequestMapping")
    public String testRequestMapping(@RequestParam(name = "firstname") String firstName,
                                     @RequestParam String lastName){
        return "name = " + firstName + lastName;
    }

    @GetMapping("/testPathVariable/{name}")
    public String testPathVariable(@PathVariable String name){
        return "name = " + name;
    }
}
