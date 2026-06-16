package com.example.cangyindian.controller;

import com.example.cangyindian.dto.OrderDTO;
import com.example.cangyindian.dto.OrderDetailDTO;
import com.example.cangyindian.entity.Orders;
import com.example.cangyindian.service.OrderService;
import com.example.cangyindian.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/order")
public class OrderController {
    
    @Autowired
    private OrderService orderService;
    
    @PostMapping
    public Result<Integer> createOrder(@RequestBody OrderDTO orderDTO) {
        Integer orderId = orderService.createOrder(orderDTO);
        if (orderId == null) {
            return Result.error("下单失败");
        }
        return Result.success("下单成功", orderId);
    }
    
    @GetMapping("/list")
    public Result<List<Orders>> getOrders(@RequestParam(required = false) Integer userId) {
        List<Orders> orders;
        if (userId != null) {
            orders = orderService.getOrdersByUserId(userId);
        } else {
            orders = orderService.getAllOrders();
        }
        return Result.success(orders);
    }
    
    @GetMapping("/{id}")
    public Result<OrderDetailDTO> getOrderDetail(@PathVariable Integer id) {
        OrderDetailDTO detail = orderService.getOrderDetail(id);
        if (detail == null) {
            return Result.error("订单不存在");
        }
        return Result.success(detail);
    }
    
    @PutMapping("/status")
    public Result<Void> updateOrderStatus(@RequestParam Integer orderId, @RequestParam Integer status) {
        boolean success = orderService.updateOrderStatus(orderId, status);
        if (!success) {
            return Result.error("更新失败");
        }
        return Result.success(null);
    }
    
    @PutMapping("/pay")
    public Result<Void> payOrder(@RequestParam Integer orderId) {
        boolean success = orderService.updatePayStatus(orderId, 1);
        if (!success) {
            return Result.error("支付失败");
        }
        return Result.success(null);
    }
}