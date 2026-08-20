package com.online.ecommerce_app.service.impl;

import com.online.ecommerce_app.entity.User;
import com.online.ecommerce_app.repository.UserRepository;
import com.online.ecommerce_app.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserRepository userRepository;

    @Override
    public User registerUser(User user) {
        log.info("Registering User: {}", user.getId());
        return userRepository.save(user);
    }

    @Override
    public User loginUser(Integer userId) {
        return getUser(userId);
    }

    @Override
    public User fetchUser(Integer userId) {
        return getUser(userId);
    }

    @Override
    public List<User> fetchUsers() {
        log.info("Retrieving all user details");
        return userRepository.findAll();
    }

    private User getUser(Integer userId) {
        log.info("Validating user: {}", userId);
        if(userRepository.findById(userId).isPresent()) {
            log.info("User: {} is available",userId);
            return userRepository.findById(userId).get();
        } else {
            log.error("Invalid User: {}",userId);
            return null;
        }
    }
}
