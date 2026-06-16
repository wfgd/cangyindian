package com.example.cangyindian.controller;

import com.example.cangyindian.dto.LoginDTO;
import com.example.cangyindian.entity.User;
import com.example.cangyindian.service.UserService;
import com.example.cangyindian.util.JwtUtil;
import com.example.cangyindian.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/user")
public class UserController {
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private JwtUtil jwtUtil;
    
    @PostMapping("/login")
    public Result<Map<String, Object>> login(@RequestBody LoginDTO loginDTO) {
        User user = userService.login(loginDTO.getUsername(), loginDTO.getPassword());
        if (user == null) {
            return Result.error("用户名或密码错误");
        }
        
        String token = jwtUtil.createToken(user.getUserId(), user.getRole());
        Map<String, Object> data = new HashMap<>();
        data.put("token", token);
        data.put("user", user);
        
        return Result.success(data);
    }
    
    @PostMapping("/register")
    public Result<User> register(@RequestBody User user) {
        User result = userService.register(user);
        if (result == null) {
            return Result.error("用户名已存在");
        }
        return Result.success("注册成功", result);
    }
    
    @GetMapping("/info")
    public Result<User> getUserInfo(@RequestHeader("Authorization") String token) {
        if (token.startsWith("Bearer ")) {
            token = token.substring(7);
        }
        Integer userId = jwtUtil.getUserIdFromToken(token);
        if (userId == null) {
            return Result.error("无效token");
        }
        User user = userService.getById(userId);
        return Result.success(user);
    }
    
    @PutMapping("/update")
    public Result<User> updateUser(@RequestBody User user, @RequestHeader("Authorization") String token) {
        if (token.startsWith("Bearer ")) {
            token = token.substring(7);
        }
        Integer userId = jwtUtil.getUserIdFromToken(token);
        if (userId == null) {
            return Result.error("无效token");
        }
        user.setUserId(userId);
        userService.updateById(user);
        return Result.success("更新成功", user);
    }
}