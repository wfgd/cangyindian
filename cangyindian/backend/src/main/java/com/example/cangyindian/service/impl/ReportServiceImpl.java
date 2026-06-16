package com.example.cangyindian.service.impl;

import com.example.cangyindian.entity.OrderItem;
import com.example.cangyindian.entity.Orders;
import com.example.cangyindian.mapper.DishMapper;
import com.example.cangyindian.mapper.OrderItemMapper;
import com.example.cangyindian.mapper.OrdersMapper;
import com.example.cangyindian.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ReportServiceImpl implements ReportService {
    
    @Autowired
    private OrdersMapper ordersMapper;
    
    @Autowired
    private OrderItemMapper orderItemMapper;
    
    @Autowired
    private DishMapper dishMapper;
    
    @Override
    public Map<String, Object> getDailyReport(String date) {
        Map<String, Object> report = new HashMap<>();
        
        List<Orders> allOrders = ordersMapper.selectAllOrders();
        double totalRevenue = 0;
        int orderCount = 0;
        
        for (Orders order : allOrders) {
            String orderDate = order.getCreateTime().toLocalDate().toString();
            if (orderDate.equals(date)) {
                if (order.getPayStatus() == 1) {
                    totalRevenue += order.getTotalPrice().doubleValue();
                }
                orderCount++;
            }
        }
        
        report.put("totalRevenue", totalRevenue);
        report.put("orderCount", orderCount);
        report.put("date", date);
        
        return report;
    }
    
    @Override
    public Map<String, Object> getWeeklyReport(String startDate, String endDate) {
        Map<String, Object> report = new HashMap<>();
        
        List<Orders> allOrders = ordersMapper.selectAllOrders();
        double totalRevenue = 0;
        int orderCount = 0;
        
        for (Orders order : allOrders) {
            String orderDate = order.getCreateTime().toLocalDate().toString();
            if (orderDate.compareTo(startDate) >= 0 && orderDate.compareTo(endDate) <= 0) {
                if (order.getPayStatus() == 1) {
                    totalRevenue += order.getTotalPrice().doubleValue();
                }
                orderCount++;
            }
        }
        
        report.put("totalRevenue", totalRevenue);
        report.put("orderCount", orderCount);
        report.put("startDate", startDate);
        report.put("endDate", endDate);
        
        return report;
    }
    
    @Override
    public Map<String, Object> getHotDishes() {
        Map<String, Object> result = new HashMap<>();
        Map<Integer, Integer> dishCount = new HashMap<>();
        
        List<Orders> allOrders = ordersMapper.selectAllOrders();
        for (Orders order : allOrders) {
            List<OrderItem> items = orderItemMapper.selectByOrderId(order.getOrderId());
            for (OrderItem item : items) {
                dishCount.put(item.getDishId(), dishCount.getOrDefault(item.getDishId(), 0) + item.getDishNum());
            }
        }
        
        List<Integer> topDishIds = dishCount.entrySet().stream()
                .sorted((a, b) -> b.getValue().compareTo(a.getValue()))
                .limit(5)
                .map(Map.Entry::getKey)
                .toList();
        
        result.put("topDishes", topDishIds);
        result.put("dishCount", dishCount);
        
        return result;
    }
}