package com.uber.userservice;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@RestController
@RequestMapping("/users")
public class UserController {

    private final Map<String, User> userStore = new ConcurrentHashMap<>();

    @PostMapping("/register")
    public ResponseEntity<User> register(@RequestBody User user) {
        String userId = "user-" + System.currentTimeMillis();
        user.setId(userId);
        userStore.put(userId, user);
        return ResponseEntity.ok(user);
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUser(@PathVariable String id) {
        User user = userStore.get(id);
        return user != null ? ResponseEntity.ok(user) : ResponseEntity.notFound().build();
    }
}
