package com.feitu.noble.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.feitu.noble.mapper.NoblePurchaseMapper;
import com.feitu.noble.domain.NoblePurchase;
import com.feitu.noble.service.INoblePurchaseService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

/**
 * 贵族消费记录Service业务层处理
 *
 * @author feitu
 * @date 2023-11-03
 */
@Service
public class NoblePurchaseServiceImpl extends ServiceImpl<NoblePurchaseMapper, NoblePurchase> implements INoblePurchaseService {
    @Autowired
    private NoblePurchaseMapper noblePurchaseMapper;

    /**
     * 查询贵族消费记录
     *
     * @param purchaseId 贵族消费记录主键
     * @return 贵族消费记录
     */
    @Override
    public NoblePurchase selectNoblePurchaseByPurchaseId(Long purchaseId) {
        return noblePurchaseMapper.selectNoblePurchaseByPurchaseId(purchaseId);
    }

    /**
     * 查询贵族消费记录列表
     *
     * @param noblePurchase 贵族消费记录
     * @return 贵族消费记录
     */
    @Override
    public List<NoblePurchase> selectNoblePurchaseList(NoblePurchase noblePurchase) {
        return noblePurchaseMapper.selectNoblePurchaseList(noblePurchase);
    }

    /**
     * 新增贵族消费记录
     *
     * @param noblePurchase 贵族消费记录
     * @return 结果
     */
    @Override
    public int insertNoblePurchase(NoblePurchase noblePurchase) {
            return noblePurchaseMapper.insertNoblePurchase(noblePurchase);
    }

    /**
     * 修改贵族消费记录
     *
     * @param noblePurchase 贵族消费记录
     * @return 结果
     */
    @Override
    public int updateNoblePurchase(NoblePurchase noblePurchase) {
        return noblePurchaseMapper.updateNoblePurchase(noblePurchase);
    }

    /**
     * 批量删除贵族消费记录
     *
     * @param purchaseIds 需要删除的贵族消费记录主键
     * @return 结果
     */
    @Override
    public int deleteNoblePurchaseByPurchaseIds(Long[] purchaseIds) {
        return noblePurchaseMapper.deleteNoblePurchaseByPurchaseIds(purchaseIds);
    }

    /**
     * 删除贵族消费记录信息
     *
     * @param purchaseId 贵族消费记录主键
     * @return 结果
     */
    @Override
    public int deleteNoblePurchaseByPurchaseId(Long purchaseId) {
        return noblePurchaseMapper.deleteNoblePurchaseByPurchaseId(purchaseId);
    }
}
