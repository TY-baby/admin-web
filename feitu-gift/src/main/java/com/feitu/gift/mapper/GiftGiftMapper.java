package com.feitu.gift.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.feitu.gift.domain.GiftGift;
import com.feitu.gift.domain.TemporaryList;
import com.feitu.gift.domain.dto.GiftForm;
import com.feitu.common.domain.MessageDTO;
import com.feitu.gift.domain.form.ContributeForm;
import com.feitu.gift.domain.dto.OverLiveDTO;
import com.feitu.common.domain.GiftGiftForm;
import com.feitu.gift.domain.form.HallGuildForm;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * 礼物Mapper接口
 *
 * @author feitu
 * @date 2023-11-11
 */
public interface GiftGiftMapper extends BaseMapper<GiftGift>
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
     * 删除礼物
     *
     * @param id 礼物主键
     * @return 结果
     */
    public int deleteGiftGiftById(@Param("delFlag")Long delFlag,@Param("id") Long id);

    /**
     * 批量删除礼物
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteGiftGiftByIds(@Param("delFlag") Long delFlag,@Param("ids") Long[] ids);


    int insertChram(@Param("debutLogId") Long debutLogId,@Param("id") Long id,@Param("giftDiamond") BigDecimal giftDiamond);

    TemporaryList selectChram(@Param("anchorId") Long anchorId, @Param("debutLogId") Long debutLogId);

    int updateChram(@Param("messageDTO") MessageDTO messageDTO,@Param("temporaryList") TemporaryList temporaryList);

    TemporaryList selectContribute(@Param("userId") Long userId,@Param("debutLogId") Long debutLogId);

    int insertContribute(ContributeForm contributeForm); // @Param("debutLogId") Long debutLogId,@Param("userId") Long userId,@Param("giftMultiply") BigDecimal giftMultiply

    int updateContribute(@Param("messageDTO") MessageDTO messageDTO,@Param("temporaryList") TemporaryList temporaryList);

    BigDecimal selectUserMoney(Long userId);

    BigDecimal selectAnchorMoney(Long anchorId);

    List<Long> getBroadcastMember(@Param("list") List<Long> anchorIds);

    List<GiftForm> selectIcome(@Param("userId") Long userId);

    String findAnchorName(@Param("anchorId") Long anchorId);

    List<GiftForm> selectExpenditure(@Param("userId") Long userId);

    List<OverLiveDTO> selectStatistics(Long deButLogId);

    OverLiveDTO selectUserName(Long userId);

    List<ContributeForm> getContributionList(Long deButLogId);

    List<GiftGiftForm> selectAcceptAll(@Param("userId") Long userId);

    int selectAnchor(@Param("userId") Long userId);

    List<Long> selectRoom(@Param("roomId") Long roomId,@Param("type") Long roomType);

    HallGuildForm selectHallGuild(Long roomId);

    Long getBroadcastMemberGuild(Long id);

    List<ContributeForm> getCharmList(Long deButLogId);

    String selectRoomInfo(Long roomId);

    List<GiftGift> selectGiftList();

    List<GiftGiftForm> selectAcceptThree(Long userId);

    List<GiftGiftForm> selectUserGift(Long userId);

    Integer getGiftGiftNumber();

    Integer getAnchorGift(@Param("anchorId") Long userId);

    List<Long> selectWhite();
}
