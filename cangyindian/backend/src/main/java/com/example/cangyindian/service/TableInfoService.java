package com.example.cangyindian.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.cangyindian.entity.TableInfo;

public interface TableInfoService extends IService<TableInfo> {
    
    boolean updateTableStatus(Integer tableId, Integer status);
}