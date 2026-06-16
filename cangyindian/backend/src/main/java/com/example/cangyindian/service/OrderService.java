package com.example.cangyindian.service;

import com.example.cangyindian.dto.OrderDTO;
import com.example.cangyindian.dto.OrderDetailDTO;
import com.example.cangyindian.entity.Orders;

import java.util.List;

public interface OrderService {
    
    Integer createOrder(OrderDTO orderDTO);
    
    List<Orders> getAllOrders();
    
    List<Orders> getOrdersByUserId(Integer userId);
    
    Orders getOrderById(Integer orderId);
    
    OrderDetailDTO getOrderDetail(Integer orderId);
    
    boolean updateOrderStatus(Integer orderId, Integer status);
    
    boolean updatePayStatus(Integer orderId, Integer status);
    
    List<Orders> getOrdersByTableId(Integer tableId);
}