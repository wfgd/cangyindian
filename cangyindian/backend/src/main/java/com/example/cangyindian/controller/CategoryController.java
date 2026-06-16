package com.example.cangyindian.controller;

import com.example.cangyindian.entity.Category;
import com.example.cangyindian.mapper.CategoryMapper;
import com.example.cangyindian.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/category")
public class CategoryController {
    
    @Autowired
    private CategoryMapper categoryMapper;
    
    @GetMapping("/list")
    public Result<List<Category>> getCategories() {
        List<Category> categories = categoryMapper.selectList(null);
        return Result.success(categories);
    }
    
    @GetMapping("/{id}")
    public Result<Category> getCategoryById(@PathVariable Integer id) {
        Category category = categoryMapper.selectById(id);
        if (category == null) {
            return Result.error("分类不存在");
        }
        return Result.success(category);
    }
    
    @PostMapping
    public Result<Category> addCategory(@RequestBody Category category) {
        categoryMapper.insert(category);
        return Result.success("添加成功", category);
    }
    
    @PutMapping
    public Result<Category> updateCategory(@RequestBody Category category) {
        categoryMapper.updateById(category);
        return Result.success("更新成功", category);
    }
    
    @DeleteMapping("/{id}")
    public Result<Void> deleteCategory(@PathVariable Integer id) {
        categoryMapper.deleteById(id);
        return Result.success(null);
    }
}