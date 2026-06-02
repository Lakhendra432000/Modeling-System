package com.ott.streaming.services;

import com.ott.streaming.model.User;
import com.ott.streaming.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;
    public void addUser(User user){
        userRepository.save(user);


    }
}
