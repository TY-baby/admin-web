package com.feitu.app.mapper;

import com.feitu.app.domain.FeituSharedInventoryB;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

/**
* @author 淼宇
* @description 针对表【feitu_shared_inventory_b(共享清单(关联表))】的数据库操作Mapper
* @createDate 2024-01-04 14:35:55
* @Entity com.feitu.app.domain.FeituSharedInventoryB
*/
public interface FeituSharedInventoryBMapper extends BaseMapper<FeituSharedInventoryB> {

    List<FeituSharedInventoryB> getSharedInventory();
}




