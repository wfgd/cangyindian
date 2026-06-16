package com.example.cangyindian.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.cangyindian.entity.Reserve;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ReserveMapper extends BaseMapper<Reserve> {
    
    List<Reserve> selectByUserId(Integer userId);
}