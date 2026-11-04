package com.feitu.gift.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.feitu.gift.mapper.GiftAnchorProportionMapper;
import com.feitu.gift.domain.GiftAnchorProportion;
import com.feitu.gift.service.IGiftAnchorProportionService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

/**
 * 抽成比例Service业务层处理
 *
 * @author feitu
 * @date 2023-11-28
 */
@Service
public class GiftAnchorProportionServiceImpl extends ServiceImpl<GiftAnchorProportionMapper, GiftAnchorProportion> implements IGiftAnchorProportionService {
    @Autowired
    private GiftAnchorProportionMapper giftAnchorProportionMapper;

    /**
     * 查询抽成比例
     *
     * @param id 抽成比例主键
     * @return 抽成比例
     */
    @Override
    public GiftAnchorProportion selectGiftAnchorProportionById(Long id) {
        return giftAnchorProportionMapper.selectGiftAnchorProportionById(id);
    }

    /**
     * 查询抽成比例列表
     *
     * @param giftAnchorProportion 抽成比例
     * @return 抽成比例
     */
    @Override
    public List<GiftAnchorProportion> selectGiftAnchorProportionList(GiftAnchorProportion giftAnchorProportion) {
        return giftAnchorProportionMapper.selectGiftAnchorProportionList(giftAnchorProportion);
    }

    /**
     * 新增抽成比例
     *
     * @param giftAnchorProportion 抽成比例
     * @return 结果
     */
    @Override
    public int insertGiftAnchorProportion(GiftAnchorProportion giftAnchorProportion) {
            return giftAnchorProportionMapper.insertGiftAnchorProportion(giftAnchorProportion);
    }

    /**
     * 修改抽成比例
     *
     * @param giftAnchorProportion 抽成比例
     * @return 结果
     */
    @Override
    public int updateGiftAnchorProportion(GiftAnchorProportion giftAnchorProportion) {
        return giftAnchorProportionMapper.updateGiftAnchorProportion(giftAnchorProportion);
    }

    /**
     * 批量删除抽成比例
     *
     * @param ids 需要删除的抽成比例主键
     * @return 结果
     */
    @Override
    public int deleteGiftAnchorProportionByIds(Long[] ids) {
        return giftAnchorProportionMapper.deleteGiftAnchorProportionByIds(ids);
    }

    /**
     * 删除抽成比例信息
     *
     * @param id 抽成比例主键
     * @return 结果
     */
    @Override
    public int deleteGiftAnchorProportionById(Long id) {
        return giftAnchorProportionMapper.deleteGiftAnchorProportionById(id);
    }
}
