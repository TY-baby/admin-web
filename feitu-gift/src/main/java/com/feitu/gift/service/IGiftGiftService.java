package com.feitu.gift.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.common.core.domain.entity.SysUserInformation;
import com.feitu.common.domain.MessageDTO;
import com.feitu.gift.domain.GiftGift;
import com.feitu.gift.domain.TemporaryList;
import com.feitu.common.domain.GiftDTO;
import com.feitu.gift.domain.dto.GiftForm;
import com.feitu.gift.domain.dto.GiveGift;
import com.feitu.gift.domain.dto.OverLiveDTO;
import com.feitu.gift.domain.form.BoxGiftFrom;
import com.feitu.gift.domain.form.ContributeForm;
import com.feitu.common.domain.GiftGiftForm;
import com.feitu.gift.domain.form.HallGuildForm;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * 礼物Service接口
 *
 * @author feitu
 * @date 2023-11-11
 */
public interface IGiftGiftService extends IService<GiftGift>
{
    /**
     * 查询礼物
     *
     * @param id 礼物主键
     * @return 礼物
     */
    public GiftGift selectGiftGiftById(Long id);

    /**
     * 查询礼物列表
     *
     * @param giftGift 礼物
     * @return 礼物集合
     */
    public List<GiftGift> selectGiftGiftList(GiftGift giftGift);

    /**
     * 新增礼物
     *
     * @param giftGift 礼物
     * @return 结果
     */
    public int insertGiftGift(GiftGift giftGift);

    /**
     * 修改礼物
     *
     * @param giftGift 礼物
     * @return 结果
     */
    public int updateGiftGift(GiftGift giftGift);

    /**
     * 批量删除礼物
     *
     * @param ids 需要删除的礼物主键集合
     * @return 结果
     */
    public int deleteGiftGiftByIds(Long delFlag,Long[] ids);


    List<GiftGiftForm>  addGiftToAchor(GiftDTO giftDTO);

    int giveUserGift(GiveGift giveGift);

    List<GiftGift> getGiftList();

    List<OverLiveDTO> statistics(Long deButLogId);

    List<GiftForm> getIncome();

    List<GiftForm> getExpenditure();

    List<ContributeForm> getContributionList(Long deButLogId);

    Map<String, Object> giftWall(Long userId);

    TemporaryList selectChram(Long id, Long debutLogId);

    List<GiftGiftForm> boxGive(BoxGiftFrom boxGiftFrom);

    int cleanUpCharm(GiftDTO giftDTO);


    List<ContributeForm> getCharmList(Long deButLogId);



    void sendMessage(GiftDTO giftDTO,
                     BigDecimal giftMultiply, //礼物价值
                     HallGuildForm hallGuildForm, // 公会信息
                     GiftGift giftGift, // 礼物信息
                     Long id, //主播id
                     Long snowFlakeId, // 雪花id
                     BigDecimal anchorSubtract, // 主播所得
                     Long userId);

    int insertGiftBox(GiftGift giftGift);


    List<GiftGift> selectAcceptAll(Long userId);

    public Map<String,Integer> getGiftGiftNumber(Long userId);
}
