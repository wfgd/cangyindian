package com.example.cangyindian.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.cangyindian.entity.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<User> {
}