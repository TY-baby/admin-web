package com.feitu.hunt.service.impl;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feitu.hunt.mapper.HuntUserLuckMapper;
import com.feitu.hunt.pojo.entity.HuntUserLuck;
import com.feitu.hunt.service.IHuntUserLuckService;
import org.springframework.stereotype.Service;

import java.util.Date;

/**
 * @author 达旭东
 * @description 针对表【feitu_hunt_user_luck(幸运夺宝-用户关联表 记录幸运值)】的数据库操作Service实现
 * @createDate 2024-02-28 13:52:01
 */
@Service
public class HuntUserLuckServiceImpl extends ServiceImpl<HuntUserLuckMapper, HuntUserLuck>
        implements IHuntUserLuckService {

    @Override
    public HuntUserLuck getByUserIdAndHuntId(Long userId, Long huntId) {
        if (null == userId || null == huntId) {
            return null;
        }
        HuntUserLuck one = super.getOne(Wrappers.<HuntUserLuck>lambdaQuery().eq(HuntUserLuck::getUserId, userId).eq(HuntUserLuck::getHuntId, huntId));
        if (one == null) {
            //没有幸运值,初始化一个幸运值
            HuntUserLuck luck = new HuntUserLuck();
            luck.setHuntId(huntId);
            luck.setUserId(userId);
            luck.setCTime(new Date());
            super.save(luck);
            return super.getOne(Wrappers.<HuntUserLuck>lambdaQuery().eq(HuntUserLuck::getUserId, userId).eq(HuntUserLuck::getHuntId, huntId));
        } else {
            return one;
        }

    }
}




