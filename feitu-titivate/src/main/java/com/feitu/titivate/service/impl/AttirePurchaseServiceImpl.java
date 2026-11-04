package com.feitu.titivate.service.impl;

import com.feitu.titivate.domain.AttirePurchase;
import com.feitu.titivate.mapper.AttirePurchaseMapper;
import com.feitu.titivate.service.IAttirePurchaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 装扮购买记录Service业务层处理
 *
 * @author feitu
 * @date 2023-10-12
 */
@Service
public class AttirePurchaseServiceImpl implements IAttirePurchaseService
{
    @Autowired
    private AttirePurchaseMapper attirePurchaseMapper;

    /**
     * 查询装扮购买记录
     *
     * @param id 装扮购买记录主键
     * @return 装扮购买记录
     */
    @Override
    public AttirePurchase selectAttirePurchaseById(Long id)
    {
        return attirePurchaseMapper.selectAttirePurchaseById(id);
    }

    /**
     * 查询装扮购买记录列表
     *
     * @param attirePurchase 装扮购买记录
     * @return 装扮购买记录
     */
    @Override
    public List<AttirePurchase> selectAttirePurchaseList(AttirePurchase attirePurchase)
    {
        return attirePurchaseMapper.selectAttirePurchaseList(attirePurchase);
    }

    /**
     * 新增装扮购买记录
     *
     * @param attirePurchase 装扮购买记录
     * @return 结果
     */
    @Override
    public int insertAttirePurchase(AttirePurchase attirePurchase)
    {
        int attirePurchase1 = attirePurchaseMapper.insertAttirePurchase(attirePurchase);
        return attirePurchase1;
    }

    /**
     * 修改装扮购买记录
     *
     * @param attirePurchase 装扮购买记录
     * @return 结果
     */
    @Override
    public int updateAttirePurchase(AttirePurchase attirePurchase)
    {
        return attirePurchaseMapper.updateAttirePurchase(attirePurchase);
    }

    /**
     * 批量删除装扮购买记录
     *
     * @param ids 需要删除的装扮购买记录主键
     * @return 结果
     */
    @Override
    public int deleteAttirePurchaseByIds(Long[] ids)
    {
        return attirePurchaseMapper.deleteAttirePurchaseByIds(ids);
    }

    /**
     * 删除装扮购买记录信息
     *
     * @param id 装扮购买记录主键
     * @return 结果
     */
    @Override
    public int deleteAttirePurchaseById(Long id)
    {
        return attirePurchaseMapper.deleteAttirePurchaseById(id);
    }
}
