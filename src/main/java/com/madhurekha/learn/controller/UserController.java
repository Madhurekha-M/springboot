package com.madhurekha.learn.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.madhurekha.learn.model.User;
import com.madhurekha.learn.service.UserService;

@CrossOrigin
@RestController
public class UserController {

    @Autowired
    private UserService userService;
    @PostMapping("/save")
    public ResponseEntity<User> saveUser(@RequestBody User user){
        User newUser=userService.createUser(user);
        return ResponseEntity.status(201).body(newUser);

    }
    @GetMapping("/all")
    public ResponseEntity<List<User>> getAllUser(){
        List<User> users=userService.getAllUser();
        return ResponseEntity.status(200).body(users);

    }
    @PutMapping("/user/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody User user){
        User updatedUser= userService.updateUserById(id, user);
        return ResponseEntity.status(200).body(updatedUser);

    }
    @DeleteMapping("/user/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id){
        userService.deleteUserById(id);
        return ResponseEntity.status(200).body("User record delete successfully");
    }
}
