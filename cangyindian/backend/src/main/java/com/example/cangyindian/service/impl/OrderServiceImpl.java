package com.example.cangyindian.service.impl;

import com.example.cangyindian.dto.OrderDTO;
import com.example.cangyindian.dto.OrderDetailDTO;
import com.example.cangyindian.entity.Dish;
import com.example.cangyindian.entity.OrderItem;
import com.example.cangyindian.entity.Orders;
import com.example.cangyindian.entity.TableInfo;
import com.example.cangyindian.entity.User;
import com.example.cangyindian.mapper.DishMapper;
import com.example.cangyindian.mapper.OrderItemMapper;
import com.example.cangyindian.mapper.OrdersMapper;
import com.example.cangyindian.mapper.TableInfoMapper;
import com.example.cangyindian.mapper.UserMapper;
import com.example.cangyindian.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {
    
    @Autowired
    private OrdersMapper ordersMapper;
    
    @Autowired
    private OrderItemMapper orderItemMapper;
    
    @Autowired
    private DishMapper dishMapper;
    
    @Autowired
    private TableInfoMapper tableInfoMapper;
    
    @Autowired
    private UserMapper userMapper;
    
    @Override
    @Transactional
    public Integer createOrder(OrderDTO orderDTO) {
        Orders order = new Orders();
        order.setUserId(orderDTO.getUserId());
        order.setTableId(orderDTO.getTableId());
        order.setOrderType(orderDTO.getOrderType());
        order.setPayStatus(0);
        order.setOrderStatus(0);
        order.setCreateTime(LocalDateTime.now());
        order.setRemark(orderDTO.getRemark());
        
        BigDecimal totalPrice = BigDecimal.ZERO;
        for (var item : orderDTO.getItems()) {
            Dish dish = dishMapper.selectById(item.getDishId());
            if (dish != null && dish.getStock() >= item.getDishNum()) {
                totalPrice = totalPrice.add(dish.getPrice().multiply(BigDecimal.valueOf(item.getDishNum())));
            }
        }
        order.setTotalPrice(totalPrice);
        
        ordersMapper.insert(order);
        
        for (var item : orderDTO.getItems()) {
            Dish dish = dishMapper.selectById(item.getDishId());
            if (dish != null && dish.getStock() >= item.getDishNum()) {
                OrderItem orderItem = new OrderItem();
                orderItem.setOrderId(order.getOrderId());
                orderItem.setDishId(item.getDishId());
                orderItem.setDishNum(item.getDishNum());
                orderItem.setSinglePrice(dish.getPrice());
                orderItemMapper.insert(orderItem);
                
                dish.setStock(dish.getStock() - item.getDishNum());
                dishMapper.updateById(dish);
            }
        }
        
        if (orderDTO.getTableId() != null) {
            TableInfo table = tableInfoMapper.selectById(orderDTO.getTableId());
            if (table != null) {
                table.setStatus(1);
                tableInfoMapper.updateById(table);
            }
        }
        
        return order.getOrderId();
    }
    
    @Override
    public List<Orders> getAllOrders() {
        return ordersMapper.selectAllOrders();
    }
    
    @Override
    public List<Orders> getOrdersByUserId(Integer userId) {
        return ordersMapper.selectByUserId(userId);
    }
    
    @Override
    public Orders getOrderById(Integer orderId) {
        return ordersMapper.selectById(orderId);
    }
    
    @Override
    public OrderDetailDTO getOrderDetail(Integer orderId) {
        Orders order = ordersMapper.selectById(orderId);
        if (order == null) {
            return null;
        }
        
        OrderDetailDTO detail = new OrderDetailDTO();
        detail.setOrderId(order.getOrderId());
        detail.setUserId(order.getUserId());
        detail.setTableId(order.getTableId());
        detail.setOrderType(order.getOrderType());
        detail.setTotalPrice(order.getTotalPrice().doubleValue());
        detail.setPayStatus(order.getPayStatus());
        detail.setOrderStatus(order.getOrderStatus());
        detail.setCreateTime(order.getCreateTime().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        detail.setRemark(order.getRemark());
        
        User user = userMapper.selectById(order.getUserId());
        if (user != null) {
            detail.setUsername(user.getUsername());
        }
        
        TableInfo table = tableInfoMapper.selectById(order.getTableId());
        if (table != null) {
            detail.setTableNo(String.valueOf(table.getTableNo()));
        }
        
        List<OrderItem> items = orderItemMapper.selectByOrderId(orderId);
        List<OrderDetailDTO.OrderItemInfo> itemInfos = new ArrayList<>();
        for (OrderItem item : items) {
            OrderDetailDTO.OrderItemInfo info = new OrderDetailDTO.OrderItemInfo();
            info.setItemId(item.getItemId());
            info.setDishId(item.getDishId());
            info.setDishNum(item.getDishNum());
            info.setSinglePrice(item.getSinglePrice().doubleValue());
            
            Dish dish = dishMapper.selectById(item.getDishId());
            if (dish != null) {
                info.setDishName(dish.getDishName());
                info.setImage(dish.getImage());
            }
            itemInfos.add(info);
        }
        detail.setItems(itemInfos);
        
        return detail;
    }
    
    @Override
    @Transactional
    public boolean updateOrderStatus(Integer orderId, Integer status) {
        Orders order = ordersMapper.selectById(orderId);
        if (order == null) {
            return false;
        }
        
        order.setOrderStatus(status);
        ordersMapper.updateById(order);
        
        if (status == 4) {
            if (order.getTableId() != null) {
                TableInfo table = tableInfoMapper.selectById(order.getTableId());
                if (table != null) {
                    table.setStatus(0);
                    tableInfoMapper.updateById(table);
                }
            }
        }
        
        return true;
    }
    
    @Override
    public boolean updatePayStatus(Integer orderId, Integer status) {
        Orders order = ordersMapper.selectById(orderId);
        if (order == null) {
            return false;
        }
        order.setPayStatus(status);
        ordersMapper.updateById(order);
        return true;
    }
    
    @Override
    public List<Orders> getOrdersByTableId(Integer tableId) {
        return ordersMapper.selectByTableId(tableId);
    }
}