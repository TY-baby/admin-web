package com.feitu.app.mapper;

import com.feitu.app.domain.FeituSharedInventoryA;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

/**
* @author 淼宇
* @description 针对表【feitu_shared_inventory_a(共享清单（服务表）)】的数据库操作Mapper
* @createDate 2024-01-04 14:17:27
* @Entity com.feitu.app.domain.FeituSharedInventoryA
*/
public interface FeituSharedInventoryAMapper extends BaseMapper<FeituSharedInventoryA> {

    List<FeituSharedInventoryA> GetSharedInventory();
}




