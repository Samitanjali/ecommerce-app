package com.online.ecommerce_app.service;

import com.online.ecommerce_app.entity.User;

import java.util.List;

public interface UserService {
    User registerUser(User user);
    User loginUser(Integer userId);
    User fetchUser(Integer userId);
    List<User> fetchUsers();
}
