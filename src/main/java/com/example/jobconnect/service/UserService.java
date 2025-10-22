package com.example.jobconnect.service;
import java.util.List;

import com.example.jobconnect.entity.User;

public interface UserService {
    User registerUser(User user);
    String login(String username, String password);
    List<User> getAllUsers();
}


