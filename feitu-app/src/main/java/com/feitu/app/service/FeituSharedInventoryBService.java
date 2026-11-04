package com.feitu.app.service;

import com.feitu.app.domain.FeituSharedInventoryB;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
* @author 淼宇
* @description 针对表【feitu_shared_inventory_b(共享清单(关联表))】的数据库操作Service
* @createDate 2024-01-04 14:35:55
*/
public interface FeituSharedInventoryBService extends IService<FeituSharedInventoryB> {

    List<FeituSharedInventoryB> getSharedInventory();
}
