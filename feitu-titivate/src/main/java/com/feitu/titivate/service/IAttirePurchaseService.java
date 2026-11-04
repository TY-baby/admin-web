package com.feitu.titivate.service;

import java.util.List;
import com.feitu.titivate.domain.AttirePurchase;

/**
 * 装扮购买记录Service接口
 * 
 * @author feitu
 * @date 2023-10-12
 */
public interface IAttirePurchaseService 
{
    /**
     * 查询装扮购买记录
     * 
     * @param id 装扮购买记录主键
     * @return 装扮购买记录
     */
    public AttirePurchase selectAttirePurchaseById(Long id);

    /**
     * 查询装扮购买记录列表
     * 
     * @param attirePurchase 装扮购买记录
     * @return 装扮购买记录集合
     */
    public List<AttirePurchase> selectAttirePurchaseList(AttirePurchase attirePurchase);

    /**
     * 新增装扮购买记录
     * 
     * @param attirePurchase 装扮购买记录
     * @return 结果
     */
    public int insertAttirePurchase(AttirePurchase attirePurchase);

    /**
     * 修改装扮购买记录
     * 
     * @param attirePurchase 装扮购买记录
     * @return 结果
     */
    public int updateAttirePurchase(AttirePurchase attirePurchase);

    /**
     * 批量删除装扮购买记录
     * 
     * @param ids 需要删除的装扮购买记录主键集合
     * @return 结果
     */
    public int deleteAttirePurchaseByIds(Long[] ids);

    /**
     * 删除装扮购买记录信息
     * 
     * @param id 装扮购买记录主键
     * @return 结果
     */
    public int deleteAttirePurchaseById(Long id);
}
