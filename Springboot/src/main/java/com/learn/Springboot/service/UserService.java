package com.learn.springboot.service;

import com.learn.springboot.model.UserEntity;
import com.learn.springboot.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    UserRepository userRepository;

    public List<UserEntity> findAll(){
        return userRepository.findAll();
    }

    public List<UserEntity> findByName(String name){
        return userRepository.findByName(name);
    }

    public UserEntity saveUser(UserEntity user){
        return userRepository.save(user);
    }
}
