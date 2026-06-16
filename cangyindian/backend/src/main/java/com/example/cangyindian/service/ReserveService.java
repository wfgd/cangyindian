package com.example.cangyindian.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.cangyindian.dto.ReserveDTO;
import com.example.cangyindian.entity.Reserve;

import java.util.List;

public interface ReserveService extends IService<Reserve> {
    
    Integer createReserve(ReserveDTO reserveDTO);
    
    List<Reserve> getReservesByUserId(Integer userId);
    
    boolean updateReserveStatus(Integer reserveId, Integer status);
}