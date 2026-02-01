package com.arpan.blog_app.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import com.arpan.blog_app.entities.User;
import com.arpan.blog_app.exceptions.ResourceNotFoundException;
import com.arpan.blog_app.repositories.UserRepo;

public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepo userRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        
        User user = this.userRepo.findByEmail(username).orElseThrow(()-> new ResourceNotFoundException("username", "username", username));
        return user;
    }
    
}
