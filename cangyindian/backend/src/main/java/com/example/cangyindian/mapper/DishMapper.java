package com.example.cangyindian.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.cangyindian.entity.Dish;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface DishMapper extends BaseMapper<Dish> {
    
    List<Dish> selectByCategoryId(Integer categoryId);
}