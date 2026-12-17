package com.billiards.app.controller;

import com.billiards.app.entity.User;
import com.billiards.app.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth") // 对齐前端的 /api/auth
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    // 1. 登录接口
    @PostMapping("/login") // 对齐前端的 /login
    public Map<String, Object> login(@RequestBody User loginUser) { // 必须用 @RequestBody 接收 JSON
        Map<String, Object> response = new HashMap<>();

        Optional<User> userOpt = userRepository.findByUsername(loginUser.getUsername());

        if (userOpt.isPresent() && userOpt.get().getPassword().equals(loginUser.getPassword())) {
            response.put("code", 200);
            response.put("message", "登录成功");
            response.put("data", userOpt.get()); // 把用户信息返回给前端
        } else {
            response.put("code", 400);
            response.put("message", "用户名或密码错误");
        }
        return response;
    }

    // 2. 注册接口
    @PostMapping("/register")
    public Map<String, Object> register(@RequestBody User newUser) {
        Map<String, Object> response = new HashMap<>();

        if (userRepository.findByUsername(newUser.getUsername()).isPresent()) {
            response.put("code", 400);
            response.put("message", "用户名已被注册");
            return response;
        }

        newUser.setJoinDate(LocalDate.now());
        if (newUser.getNickname() == null || newUser.getNickname().trim().isEmpty()) {
            newUser.setNickname(newUser.getUsername());
        }

        userRepository.save(newUser);

        response.put("code", 200);
        response.put("message", "注册成功");
        return response;
    }

    // 返回所有注册过的用户给前端
    @GetMapping("/users")
    public Map<String, Object> getAllUsers() {
        Map<String, Object> response = new HashMap<>();
        response.put("code", 200);
        response.put("data", userRepository.findAll());
        return response;
    }
}