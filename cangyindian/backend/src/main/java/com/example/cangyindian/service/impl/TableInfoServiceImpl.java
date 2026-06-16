package com.example.cangyindian.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.cangyindian.entity.TableInfo;
import com.example.cangyindian.mapper.TableInfoMapper;
import com.example.cangyindian.service.TableInfoService;
import org.springframework.stereotype.Service;

@Service
public class TableInfoServiceImpl extends ServiceImpl<TableInfoMapper, TableInfo> implements TableInfoService {
    
    @Override
    public boolean updateTableStatus(Integer tableId, Integer status) {
        TableInfo table = getById(tableId);
        if (table == null) {
            return false;
        }
        table.setStatus(status);
        return updateById(table);
    }
}