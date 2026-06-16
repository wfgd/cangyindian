package com.example.cangyindian.controller;

import com.example.cangyindian.entity.TableInfo;
import com.example.cangyindian.service.TableInfoService;
import com.example.cangyindian.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/table")
public class TableController {
    
    @Autowired
    private TableInfoService tableInfoService;
    
    @GetMapping("/list")
    public Result<List<TableInfo>> getTables() {
        List<TableInfo> tables = tableInfoService.list();
        return Result.success(tables);
    }
    
    @GetMapping("/{id}")
    public Result<TableInfo> getTableById(@PathVariable Integer id) {
        TableInfo table = tableInfoService.getById(id);
        if (table == null) {
            return Result.error("桌台不存在");
        }
        return Result.success(table);
    }
    
    @PostMapping
    public Result<TableInfo> addTable(@RequestBody TableInfo tableInfo) {
        tableInfoService.save(tableInfo);
        return Result.success("添加成功", tableInfo);
    }
    
    @PutMapping
    public Result<TableInfo> updateTable(@RequestBody TableInfo tableInfo) {
        tableInfoService.updateById(tableInfo);
        return Result.success("更新成功", tableInfo);
    }
    
    @DeleteMapping("/{id}")
    public Result<Void> deleteTable(@PathVariable Integer id) {
        tableInfoService.removeById(id);
        return Result.success(null);
    }
    
    @PutMapping("/status")
    public Result<Void> updateTableStatus(@RequestParam Integer tableId, @RequestParam Integer status) {
        boolean success = tableInfoService.updateTableStatus(tableId, status);
        if (!success) {
            return Result.error("更新失败");
        }
        return Result.success(null);
    }
}