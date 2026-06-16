package com.example.cangyindian.controller;

import com.example.cangyindian.entity.Category;
import com.example.cangyindian.entity.Dish;
import com.example.cangyindian.service.DishService;
import com.example.cangyindian.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dish")
public class DishController {
    
    @Autowired
    private DishService dishService;
    
    @GetMapping("/list")
    public Result<List<Dish>> getDishes(@RequestParam(required = false) Integer categoryId) {
        List<Dish> dishes = dishService.getDishesByCategory(categoryId);
        return Result.success(dishes);
    }
    
    @GetMapping("/{id}")
    public Result<Dish> getDishById(@PathVariable Integer id) {
        Dish dish = dishService.getById(id);
        if (dish == null) {
            return Result.error("菜品不存在");
        }
        return Result.success(dish);
    }
    
    @PostMapping
    public Result<Dish> addDish(@RequestBody Dish dish) {
        dishService.save(dish);
        return Result.success("添加成功", dish);
    }
    
    @PutMapping
    public Result<Dish> updateDish(@RequestBody Dish dish) {
        dishService.updateById(dish);
        return Result.success("更新成功", dish);
    }
    
    @DeleteMapping("/{id}")
    public Result<Void> deleteDish(@PathVariable Integer id) {
        dishService.removeById(id);
        return Result.success(null);
    }
}