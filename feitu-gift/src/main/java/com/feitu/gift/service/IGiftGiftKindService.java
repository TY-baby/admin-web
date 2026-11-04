package com.feitu.gift.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.gift.domain.GiftGiftKind;
import com.feitu.gift.domain.form.GiftKindForm;

import java.util.List;

/**
 * 礼物类型Service接口
 *
 * @author feitu
 * @date 2023-11-11
 */
public interface IGiftGiftKindService extends IService<GiftGiftKind>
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
     * 批量删除礼物类型
     *
     * @param ids 需要删除的礼物类型主键集合
     * @return 结果
     */
    public int deleteGiftGiftKindByIds(Long delFlag,Long[] ids);

    /**
     * 删除礼物类型信息
     *
     * @param id 礼物类型主键
     * @return 结果
     */
    public int deleteGiftGiftKindById(Long delFlag,Long id);

    List<GiftKindForm> getTypeList();

    List<GiftGiftKind> selectGiftKindList();
}
