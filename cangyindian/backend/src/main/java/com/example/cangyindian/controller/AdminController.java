package com.example.cangyindian.controller;

import com.example.cangyindian.entity.User;
import com.example.cangyindian.service.UserService;
import com.example.cangyindian.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/user")
public class AdminController {
    
    @Autowired
    private UserService userService;
    
    @GetMapping("/list")
    public Result<List<User>> getUsers() {
        List<User> users = userService.list();
        return Result.success(users);
    }
    
    @GetMapping("/{id}")
    public Result<User> getUserById(@PathVariable Integer id) {
        User user = userService.getById(id);
        if (user == null) {
            return Result.error("用户不存在");
        }
        return Result.success(user);
    }
    
    @PostMapping
    public Result<User> addUser(@RequestBody User user) {
        user.setRole(0);
        user.setPoints(0);
        userService.save(user);
        return Result.success("添加成功", user);
    }
    
    @PutMapping
    public Result<User> updateUser(@RequestBody User user) {
        userService.updateById(user);
        return Result.success("更新成功", user);
    }
    
    @DeleteMapping("/{id}")
    public Result<Void> deleteUser(@PathVariable Integer id) {
        userService.removeById(id);
        return Result.success(null);
    }
    
    @PutMapping("/points")
    public Result<User> updatePoints(@RequestParam Integer userId, @RequestParam Integer points) {
        User user = userService.getById(userId);
        if (user == null) {
            return Result.error("用户不存在");
        }
        user.setPoints(user.getPoints() + points);
        userService.updateById(user);
        return Result.success(user);
    }
}