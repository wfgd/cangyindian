package com.example.cangyindian.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.cangyindian.entity.Category;
import com.example.cangyindian.mapper.CategoryMapper;
import com.example.cangyindian.service.CategoryService;
import org.springframework.stereotype.Service;

@Service
public class CategoryServiceImpl extends ServiceImpl<CategoryMapper, Category> implements CategoryService {
}
