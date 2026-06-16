package com.example.cangyindian.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.cangyindian.entity.User;

public interface UserService extends IService<User> {
    
    User login(String username, String password);
    
    User register(User user);
}