package com.feitu.app.service;

import com.feitu.app.domain.FeituSharedInventoryA;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.Map;

/**
* @author 淼宇
* @description 针对表【feitu_shared_inventory_a(共享清单（服务表）)】的数据库操作Service
* @createDate 2024-01-04 14:17:27
*/
public interface FeituSharedInventoryAService extends IService<FeituSharedInventoryA> {

    /**
     * @return com.feitu.common.core.domain.AjaxResult
     * @Date 2024/1/4 14:19
     * @Author Predator
     * @Description 共享清单接口
     **/
    Map<String, Object> getSharedInventory();
}
