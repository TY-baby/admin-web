package com.feitu.noble.mapper;

import java.util.List;
import com.feitu.noble.domain.NoblePurchase;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * 贵族消费记录Mapper接口
 * 
 * @author feitu
 * @date 2023-11-03
 */
public interface NoblePurchaseMapper extends BaseMapper<NoblePurchase>
{
    /**
     * 查询贵族消费记录
     * 
     * @param purchaseId 贵族消费记录主键
     * @return 贵族消费记录
     */
    public NoblePurchase selectNoblePurchaseByPurchaseId(Long purchaseId);

    /**
     * 查询贵族消费记录列表
     * 
     * @param noblePurchase 贵族消费记录
     * @return 贵族消费记录集合
     */
    public List<NoblePurchase> selectNoblePurchaseList(NoblePurchase noblePurchase);

    /**
     * 新增贵族消费记录
     * 
     * @param noblePurchase 贵族消费记录
     * @return 结果
     */
    public int insertNoblePurchase(NoblePurchase noblePurchase);

    /**
     * 修改贵族消费记录
     * 
     * @param noblePurchase 贵族消费记录
     * @return 结果
     */
    public int updateNoblePurchase(NoblePurchase noblePurchase);

    /**
     * 删除贵族消费记录
     * 
     * @param purchaseId 贵族消费记录主键
     * @return 结果
     */
    public int deleteNoblePurchaseByPurchaseId(Long purchaseId);

    /**
     * 批量删除贵族消费记录
     * 
     * @param purchaseIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteNoblePurchaseByPurchaseIds(Long[] purchaseIds);
}
