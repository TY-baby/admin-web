package com.feitu.gift.mapper;

import java.util.List;
import com.feitu.gift.domain.GiftAnchorProportion;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * 抽成比例Mapper接口
 * 
 * @author feitu
 * @date 2023-11-28
 */
public interface GiftAnchorProportionMapper extends BaseMapper<GiftAnchorProportion>
{
    /**
     * 查询抽成比例
     * 
     * @param id 抽成比例主键
     * @return 抽成比例
     */
    public GiftAnchorProportion selectGiftAnchorProportionById(Long id);

    /**
     * 查询抽成比例列表
     * 
     * @param giftAnchorProportion 抽成比例
     * @return 抽成比例集合
     */
    public List<GiftAnchorProportion> selectGiftAnchorProportionList(GiftAnchorProportion giftAnchorProportion);

    /**
     * 新增抽成比例
     * 
     * @param giftAnchorProportion 抽成比例
     * @return 结果
     */
    public int insertGiftAnchorProportion(GiftAnchorProportion giftAnchorProportion);

    /**
     * 修改抽成比例
     * 
     * @param giftAnchorProportion 抽成比例
     * @return 结果
     */
    public int updateGiftAnchorProportion(GiftAnchorProportion giftAnchorProportion);

    /**
     * 删除抽成比例
     * 
     * @param id 抽成比例主键
     * @return 结果
     */
    public int deleteGiftAnchorProportionById(Long id);

    /**
     * 批量删除抽成比例
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteGiftAnchorProportionByIds(Long[] ids);
}
