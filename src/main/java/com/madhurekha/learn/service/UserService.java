package com.madhurekha.learn.service;

import java.util.List;

import com.madhurekha.learn.model.User;

public interface UserService {
    //CURD
    User createUser(User user);
    List<User> getAllUser();
    User updateUserById(Long id,User user);
    void deleteUserById(Long id);


}
