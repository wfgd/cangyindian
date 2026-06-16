package com.example.cangyindian.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.cangyindian.entity.OrderItem;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface OrderItemMapper extends BaseMapper<OrderItem> {
    
    List<OrderItem> selectByOrderId(Integer orderId);
}