package com.example.cangyindian.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.cangyindian.entity.Dish;
import com.example.cangyindian.mapper.DishMapper;
import com.example.cangyindian.service.DishService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DishServiceImpl extends ServiceImpl<DishMapper, Dish> implements DishService {
    
    @Override
    public List<Dish> getDishesByCategory(Integer categoryId) {
        if (categoryId == null) {
            return getAllDishes();
        }
        return baseMapper.selectByCategoryId(categoryId);
    }
    
    @Override
    public List<Dish> getAllDishes() {
        QueryWrapper<Dish> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("status", 1);
        return list(queryWrapper);
    }
}