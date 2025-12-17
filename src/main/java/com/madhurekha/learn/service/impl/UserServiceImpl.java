package com.madhurekha.learn.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.madhurekha.learn.model.User;
import com.madhurekha.learn.repository.UserRepository;
import com.madhurekha.learn.service.UserService;

@Service
public class UserServiceImpl implements UserService{
@Autowired
private UserRepository userRepository;

    @Override
    public User createUser(User user) {
        return userRepository.save(user);

    }

    @Override
    public List<User> getAllUser() {
        return userRepository.findAll();
    }

    @Override
    public User updateUserById(Long id, User user) {
        Optional<User> existingUser = userRepository.findById(id);
        if(existingUser.isPresent()){
            User isUser = existingUser.get();
            isUser.setName(user.getName());
            isUser.setEmail(user.getEmail());
            isUser.setRole(user.getRole());
            isUser.setPassword(user.getPassword());
            return userRepository.save(isUser);
        }
        return null;
    }

    @Override
    public void deleteUserById(Long id) {
        userRepository.deleteById(id);
    }
    
}
