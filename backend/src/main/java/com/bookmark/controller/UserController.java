package com.bookmark.controller;

import com.bookmark.entity.User;
import com.bookmark.service.UserService;
import com.bookmark.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public ResponseEntity<Map<String, Object>> register(@RequestBody User user) {
        User registeredUser = userService.register(user);
        Map<String, Object> result = new HashMap<>();
        result.put("message", "注册成功");
        result.put("user", registeredUser);
        return ResponseEntity.ok(result);
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@RequestBody User user) {
        User loggedInUser = userService.login(user.getUsername(), user.getPassword());
        
        if (loggedInUser == null) {
            Map<String, Object> errorResult = new HashMap<>();
            errorResult.put("message", "用户名或密码错误");
            return ResponseEntity.status(401).body(errorResult);
        }
        
        String token = JwtUtil.generateToken(loggedInUser.getUsername());

        Map<String, Object> result = new HashMap<>();
        result.put("message", "登录成功");
        result.put("user", loggedInUser);
        result.put("token", token);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    public User getById(@PathVariable Long id) {
        return userService.findById(id);
    }

    @PutMapping("/{id}")
    public User update(@PathVariable Long id, @RequestBody User user) {
        user.setId(id);
        return userService.update(user);
    }
    
    @GetMapping("/current")
    public User getCurrentUser() {
        return userService.getCurrentUser();
    }
}
