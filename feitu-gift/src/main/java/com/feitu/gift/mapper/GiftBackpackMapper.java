package com.feitu.gift.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.feitu.gift.domain.GiftBackpack;
import com.feitu.common.domain.GiftGiftForm;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 礼物背包Mapper接口
 *
 * @author feitu
 * @date 2023-11-11
 */
public interface GiftBackpackMapper extends BaseMapper<GiftBackpack>
{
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
     * 删除礼物背包
     *
     * @param id 礼物背包主键
     * @return 结果
     */
    public int deleteGiftBackpackById(@Param("isDelete") Long isDelete, @Param("id") Long id);

    /**
     * 批量删除礼物背包
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteGiftBackpackByIds(@Param("isDelete") Long isDelete,@Param("ids")Long[] ids);


    List<GiftGiftForm> selectUserBack(Long userId);

    int updateUserBack(@Param("id") Long id,@Param("giftNum") Long giftNum);

    GiftBackpack selectGift(@Param("giftId") Long giftId,@Param("userId") Long userId);
}
