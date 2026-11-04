package com.feitu.gift.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.feitu.gift.domain.GiftGiftKind;
import com.feitu.common.domain.GiftGiftForm;
import com.feitu.gift.domain.form.GiftKindForm;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 礼物类型Mapper接口
 *
 * @author feitu
 * @date 2023-11-11
 */
public interface GiftGiftKindMapper extends BaseMapper<GiftGiftKind>
{
    /**
     * 查询礼物类型
     *
     * @param id 礼物类型主键
     * @return 礼物类型
     */
    public GiftGiftKind selectGiftGiftKindById(Long id);

    /**
     * 查询礼物类型列表
     *
     * @param giftGiftKind 礼物类型
     * @return 礼物类型集合
     */
    public List<GiftGiftKind> selectGiftGiftKindList(GiftGiftKind giftGiftKind);

    /**
     * 新增礼物类型
     *
     * @param giftGiftKind 礼物类型
     * @return 结果
     */
    public int insertGiftGiftKind(GiftGiftKind giftGiftKind);

    /**
     * 修改礼物类型
     *
     * @param giftGiftKind 礼物类型
     * @return 结果
     */
    public int updateGiftGiftKind(GiftGiftKind giftGiftKind);

    /**
     * 删除礼物类型
     *
     * @param id 礼物类型主键
     * @return 结果
     */
    public int deleteGiftGiftKindById(@Param("delFlag") Long delFlag,Long id);

    /**
     * 批量删除礼物类型
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteGiftGiftKindByIds(@Param("delFlag") Long delFlag,@Param("ids") Long[] ids);

    List<GiftKindForm> getTypeList();

    List<GiftGiftForm> getTreasureBoxLevel();

    List<GiftGiftKind> selectAllList();

    List<GiftGiftForm> getMyGift(Long userId);
}
