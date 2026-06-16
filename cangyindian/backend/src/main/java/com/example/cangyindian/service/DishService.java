package com.example.cangyindian.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.cangyindian.entity.Dish;

import java.util.List;

public interface DishService extends IService<Dish> {
    
    List<Dish> getDishesByCategory(Integer categoryId);
    
    List<Dish> getAllDishes();
}