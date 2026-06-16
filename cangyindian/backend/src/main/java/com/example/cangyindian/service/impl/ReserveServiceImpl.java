package com.example.cangyindian.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.cangyindian.dto.ReserveDTO;
import com.example.cangyindian.entity.Reserve;
import com.example.cangyindian.entity.TableInfo;
import com.example.cangyindian.mapper.ReserveMapper;
import com.example.cangyindian.mapper.TableInfoMapper;
import com.example.cangyindian.service.ReserveService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ReserveServiceImpl extends ServiceImpl<ReserveMapper, Reserve> implements ReserveService {
    
    @Autowired
    private TableInfoMapper tableInfoMapper;
    
    @Override
    @Transactional
    public Integer createReserve(ReserveDTO reserveDTO) {
        TableInfo table = tableInfoMapper.selectById(reserveDTO.getTableId());
        if (table == null || table.getStatus() != 0) {
            return null;
        }
        
        Reserve reserve = new Reserve();
        reserve.setUserId(reserveDTO.getUserId());
        reserve.setTableId(reserveDTO.getTableId());
        reserve.setReserveTime(reserveDTO.getReserveTime());
        reserve.setStatus(0);
        reserve.setRemark(reserveDTO.getRemark());
        
        save(reserve);
        return reserve.getReserveId();
    }
    
    @Override
    public List<Reserve> getReservesByUserId(Integer userId) {
        return baseMapper.selectByUserId(userId);
    }
    
    @Override
    public boolean updateReserveStatus(Integer reserveId, Integer status) {
        Reserve reserve = getById(reserveId);
        if (reserve == null) {
            return false;
        }
        reserve.setStatus(status);
        return updateById(reserve);
    }
}