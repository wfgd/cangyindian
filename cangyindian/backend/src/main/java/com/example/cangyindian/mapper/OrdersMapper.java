package com.example.cangyindian.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.cangyindian.entity.Orders;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface OrdersMapper extends BaseMapper<Orders> {
    
    List<Orders> selectAllOrders();
    
    List<Orders> selectByUserId(Integer userId);
    
    List<Orders> selectByTableId(Integer tableId);
}