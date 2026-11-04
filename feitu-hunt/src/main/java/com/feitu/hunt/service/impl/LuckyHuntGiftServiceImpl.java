package com.feitu.hunt.service.impl;


import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feitu.common.exception.RestAssert;
import com.feitu.hunt.mapper.LuckyHuntGiftMapper;
import com.feitu.hunt.pojo.dto.LuckyHuntGiftDTO;
import com.feitu.hunt.pojo.entity.LuckyHuntGift;
import com.feitu.hunt.pojo.vo.LuckyHuntGiftVO;
import com.feitu.hunt.service.ILuckyHuntGiftService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author 达旭东
 * @description 针对表【feitu_lucky_hunt_gift(幸运夺宝-礼物子表)】的数据库操作Service实现
 * @createDate 2024-02-27 11:43:15
 */
@Service
public class LuckyHuntGiftServiceImpl extends ServiceImpl<LuckyHuntGiftMapper, LuckyHuntGift>
        implements ILuckyHuntGiftService {

    @Override
    public List<LuckyHuntGiftVO> getList(LuckyHuntGiftDTO dto) {
        return baseMapper.getList(dto);
    }

    @Override
    public boolean saveOne(LuckyHuntGift luckyHuntGift) {
        RestAssert.fail(luckyHuntGift == null || luckyHuntGift.getHuntId() == null, "请插入数据或关联活动");
        //v2删除
//        RestAssert.fail(null == luckyHuntGift.getType(), "请输入奖品类型0礼物1兔币!");
//        RestAssert.fail(null == luckyHuntGift.getJackpot(), "请输入是否头奖0否1是!");
//        if (luckyHuntGift.getJackpot() == 1) {
//            LuckyHuntGift one = super.getOne(Wrappers.<LuckyHuntGift>lambdaQuery().eq(LuckyHuntGift::getHuntId, luckyHuntGift.getHuntId()).eq(LuckyHuntGift::getJackpot, 1));
//            RestAssert.isNull(one, "头奖已存在!");
//        }
        return super.save(luckyHuntGift);
    }

    @Override
    public List<LuckyHuntGift> getExcelList(LuckyHuntGiftDTO dto) {
        return baseMapper.getExcelList(dto);
    }
}




