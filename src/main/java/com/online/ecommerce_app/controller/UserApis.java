package com.online.ecommerce_app.controller;

import com.online.ecommerce_app.entity.User;
import com.online.ecommerce_app.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/users")
public class UserApis {
    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public ResponseEntity<User> registerUser(@RequestBody User user) {
        User userResponse = userService.registerUser(user);
        log.info("User {} has registered successfully", user.getId());
        return ResponseEntity.ok(userResponse);
    }

    @PostMapping("/login")
    public ResponseEntity<User> loginUser(@RequestBody Integer userId) {
        User userResponse = userService.loginUser(userId);
        if (userResponse != null) {
            log.info("User: {} login successful", userId);
            return ResponseEntity.ok(userResponse);
        } else {
            log.error("User: {} login has failed !!!", userId);
            return ResponseEntity.ofNullable(null);
        }
    }

    @GetMapping
    public ResponseEntity<List<User>> fetchUsers() {
        List<User> users = userService.fetchUsers();
        if (users.isEmpty()) {
            log.error("No Users have registered...");
            return ResponseEntity.ofNullable(users);
        } else {
            log.info("{} users have registered.", users.size());
            return ResponseEntity.ok(users);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> fetchUserById(@PathVariable int id) {
        final User userById = userService.fetchUser(id);
        if (userById != null) {
            log.info("User: {} is available", id);
            return ResponseEntity.ok(userById);
        } else {
            log.error("User: {} is not available", id);
            return ResponseEntity.ofNullable(userById);
        }
    }
}
