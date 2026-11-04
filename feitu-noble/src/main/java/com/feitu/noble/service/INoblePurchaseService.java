package com.feitu.noble.service;

import java.util.List;
import com.feitu.noble.domain.NoblePurchase;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * 贵族消费记录Service接口
 * 
 * @author feitu
 * @date 2023-11-03
 */
public interface INoblePurchaseService extends IService<NoblePurchase>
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
     * 批量删除贵族消费记录
     * 
     * @param purchaseIds 需要删除的贵族消费记录主键集合
     * @return 结果
     */
    public int deleteNoblePurchaseByPurchaseIds(Long[] purchaseIds);

    /**
     * 删除贵族消费记录信息
     * 
     * @param purchaseId 贵族消费记录主键
     * @return 结果
     */
    public int deleteNoblePurchaseByPurchaseId(Long purchaseId);
}
