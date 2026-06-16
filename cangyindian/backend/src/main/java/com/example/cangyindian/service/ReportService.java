package com.example.cangyindian.service;

import java.util.Map;

public interface ReportService {
    
    Map<String, Object> getDailyReport(String date);
    
    Map<String, Object> getWeeklyReport(String startDate, String endDate);
    
    Map<String, Object> getHotDishes();
}