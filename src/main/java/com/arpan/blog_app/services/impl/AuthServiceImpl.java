package com.arpan.blog_app.services.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.arpan.blog_app.payloads.UserDto;
import com.arpan.blog_app.services.AuthService;
import com.arpan.blog_app.services.UserService;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    
    @Autowired
    UserService userService;
    
    @Override
    public UserDto registerUser(UserDto userDto) {

        return userService.createUser(userDto);
       
    }
    
}
