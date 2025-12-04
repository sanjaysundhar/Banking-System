package com.banking.banking_system.serviceImp;

import com.banking.banking_system.security.JwtUtil;
import com.banking.banking_system.common.enums.Role;

import com.banking.banking_system.model.User;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.banking.banking_system.repository.UserRepository;
import com.banking.banking_system.service.AuthService;



@Service
public class AuthServiceImp implements AuthService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private AuthenticationManager authenticationManager;

    @Override
    public User register(User user){

        if (userRepository.existsByUsername(user.getUsername())){
            throw new RuntimeException("Username is already exists.");
        }

        user.setRole(Role.CUSTOMER);

        user.setPassword(passwordEncoder.encode(user.getPassword()));


        return userRepository.save(user);
    }

    @Override
    public String logIn(String username,String password){

        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(username,password));

        if (authentication.isAuthenticated()){
            return jwtUtil.generateToken(username);
        } else {
            throw new RuntimeException("Invalid username or password.");
        }
    }



}