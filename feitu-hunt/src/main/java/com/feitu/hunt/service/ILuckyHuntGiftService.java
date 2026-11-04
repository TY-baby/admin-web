package com.feitu.hunt.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.hunt.pojo.dto.LuckyHuntGiftDTO;
import com.feitu.hunt.pojo.entity.LuckyHuntGift;
import com.feitu.hunt.pojo.vo.LuckyHuntGiftVO;

import java.util.List;

/**
 * @author 达旭东
 * @description 针对表【feitu_lucky_hunt_gift(幸运夺宝-礼物子表)】的数据库操作Service
 * @createDate 2024-02-27 11:43:15
 */
public interface ILuckyHuntGiftService extends IService<LuckyHuntGift> {

    List<LuckyHuntGiftVO> getList(LuckyHuntGiftDTO dto);

    boolean saveOne(LuckyHuntGift luckyHuntGift);

    List<LuckyHuntGift> getExcelList(LuckyHuntGiftDTO dto);
}
