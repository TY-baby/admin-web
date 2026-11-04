package com.feitu.gift.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.common.domain.GiftGiftForm;
import com.feitu.gift.domain.GiftBackpack;

import java.util.List;

/**
 * 礼物背包Service接口
 *
 * @author feitu
 * @date 2023-11-11
 */
public interface IGiftBackpackService extends IService<GiftBackpack> {
    /**
     * 查询礼物背包
     *
     * @param id 礼物背包主键
     * @return 礼物背包
     */
    public GiftBackpack selectGiftBackpackById(Long id);

    /**
     * 查询礼物背包列表
     *
     * @param giftBackpack 礼物背包
     * @return 礼物背包集合
     */
    public List<GiftBackpack> selectGiftBackpackList(GiftBackpack giftBackpack);

    /**
     * 新增礼物背包
     *
     * @param giftBackpack 礼物背包
     * @return 结果
     */
    public int insertGiftBackpack(GiftBackpack giftBackpack);

    /**
     * 修改礼物背包
     *
     * @param giftBackpack 礼物背包
     * @return 结果
     */
    public int updateGiftBackpack(GiftBackpack giftBackpack);

    /**
     * 批量删除礼物背包
     *
     * @param ids 需要删除的礼物背包主键集合
     * @return 结果
     */
    public int deleteGiftBackpackByIds(Long isDelete, Long[] ids);

    /**
     * 删除礼物背包信息
     *
     * @param id 礼物背包主键
     * @return 结果
     */
    public int deleteGiftBackpackById(Long isDelete, Long id);

    List<GiftGiftForm> selectUserBack(Long userId);

    int updateUserBack(Long id, Long giftNum);

    GiftBackpack selectGift(Long giftId, Long userId);

    int updateGift(GiftBackpack giftBackpack);

    /**
     * 礼物入背包
     *
     * @param giftBackpack 礼物集合
     */
    boolean giftToBackpack(GiftBackpack giftBackpack);

    /**
     * 批量礼物入背包
     *
     * @param giftList 礼物集合
     */
    boolean giftToBackpackBatch(List<GiftBackpack> giftList);


}
