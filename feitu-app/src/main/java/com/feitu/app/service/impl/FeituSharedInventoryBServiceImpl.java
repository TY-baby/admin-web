package com.feitu.app.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feitu.app.domain.FeituSharedInventoryB;
import com.feitu.app.service.FeituSharedInventoryBService;
import com.feitu.app.mapper.FeituSharedInventoryBMapper;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @author 淼宇
* @description 针对表【feitu_shared_inventory_b(共享清单(关联表))】的数据库操作Service实现
* @createDate 2024-01-04 14:35:55
*/
@Service
public class FeituSharedInventoryBServiceImpl extends ServiceImpl<FeituSharedInventoryBMapper, FeituSharedInventoryB>
    implements FeituSharedInventoryBService{

    @Override
    public List<FeituSharedInventoryB> getSharedInventory() {
        return baseMapper.getSharedInventory();
    }
}




