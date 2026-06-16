package com.example.cangyindian.controller;

import com.example.cangyindian.dto.ReserveDTO;
import com.example.cangyindian.entity.Reserve;
import com.example.cangyindian.service.ReserveService;
import com.example.cangyindian.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reserve")
public class ReserveController {
    
    @Autowired
    private ReserveService reserveService;
    
    @PostMapping
    public Result<Integer> createReserve(@RequestBody ReserveDTO reserveDTO) {
        Integer reserveId = reserveService.createReserve(reserveDTO);
        if (reserveId == null) {
            return Result.error("预约失败，桌台不可用");
        }
        return Result.success("预约成功", reserveId);
    }
    
    @GetMapping("/list")
    public Result<List<Reserve>> getReserves(@RequestParam Integer userId) {
        List<Reserve> reserves = reserveService.getReservesByUserId(userId);
        return Result.success(reserves);
    }
    
    @GetMapping("/{id}")
    public Result<Reserve> getReserveById(@PathVariable Integer id) {
        Reserve reserve = reserveService.getById(id);
        if (reserve == null) {
            return Result.error("预约不存在");
        }
        return Result.success(reserve);
    }
    
    @PutMapping("/status")
    public Result<Void> updateReserveStatus(@RequestParam Integer reserveId, @RequestParam Integer status) {
        boolean success = reserveService.updateReserveStatus(reserveId, status);
        if (!success) {
            return Result.error("更新失败");
        }
        return Result.success(null);
    }
}