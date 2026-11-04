package com.feitu.hunt.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.hunt.pojo.entity.HuntUserLuck;

/**
 * @author 达旭东
 * @description 针对表【feitu_hunt_user_luck(幸运夺宝-用户关联表 记录幸运值)】的数据库操作Service
 * @createDate 2024-02-28 13:52:01
 */
public interface IHuntUserLuckService extends IService<HuntUserLuck> {

    HuntUserLuck getByUserIdAndHuntId(Long userId, Long huntId);
}
