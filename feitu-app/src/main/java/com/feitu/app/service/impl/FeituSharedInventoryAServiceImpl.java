package com.feitu.app.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feitu.app.domain.FeituSharedInventoryA;
import com.feitu.app.domain.dto.FeituSharedInventoryADto;
import com.feitu.app.domain.dto.FeituSharedInventoryBDto;
import com.feitu.app.mapper.FeituSharedInventoryAMapper;
import com.feitu.app.service.FeituSharedInventoryAService;
import com.feitu.app.service.FeituSharedInventoryBService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

/**
* @author 淼宇
* @description 针对表【feitu_shared_inventory_a(共享清单（服务表）)】的数据库操作Service实现
* @createDate 2024-01-04 14:17:27
*/
@Service
public class FeituSharedInventoryAServiceImpl extends ServiceImpl<FeituSharedInventoryAMapper, FeituSharedInventoryA>
    implements FeituSharedInventoryAService{

    @Autowired
    private FeituSharedInventoryBService feituSharedInventoryBService;

    /**
     * @return com.feitu.common.core.domain.AjaxResult
     * @Date 2024/1/4 14:19
     * @Author Predator
     * @Description 共享清单接口
     **/
    @Override
    public Map<String, Object> getSharedInventory() {
        Map<String,Object> result = new HashMap<>();

        //获取对象共享清单A
        result.put("A",baseMapper.GetSharedInventory().stream().map(a -> {
            //转换对象
            FeituSharedInventoryADto feituSharedInventoryADto = new FeituSharedInventoryADto();
            BeanUtils.copyProperties(a, feituSharedInventoryADto, FeituSharedInventoryADto.class);
            return feituSharedInventoryADto;
        }).collect(Collectors.toList()));

        //获取共享清单B
        result.put("B",feituSharedInventoryBService.getSharedInventory().stream().map(b -> {
            //转换对象
            FeituSharedInventoryBDto feituSharedInventoryBDto = new FeituSharedInventoryBDto();
            BeanUtils.copyProperties(b, feituSharedInventoryBDto, FeituSharedInventoryBDto.class);
            return feituSharedInventoryBDto;
        }).collect(Collectors.toList()));
        return result;
    }
}




