package com.example.cangyindian.controller;

import com.example.cangyindian.service.ReportService;
import com.example.cangyindian.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/admin/report")
public class ReportController {
    
    @Autowired
    private ReportService reportService;
    
    @GetMapping("/daily")
    public Result<Map<String, Object>> getDailyReport(@RequestParam String date) {
        Map<String, Object> report = reportService.getDailyReport(date);
        return Result.success(report);
    }
    
    @GetMapping("/weekly")
    public Result<Map<String, Object>> getWeeklyReport(@RequestParam String startDate, @RequestParam String endDate) {
        Map<String, Object> report = reportService.getWeeklyReport(startDate, endDate);
        return Result.success(report);
    }
    
    @GetMapping("/hot")
    public Result<Map<String, Object>> getHotDishes() {
        Map<String, Object> result = reportService.getHotDishes();
        return Result.success(result);
    }
}