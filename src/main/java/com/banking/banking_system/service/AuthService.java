package com.banking.banking_system.service;


import com.banking.banking_system.model.User;

public interface AuthService {

    String logIn(String username, String password);

    User register(User user);

}
