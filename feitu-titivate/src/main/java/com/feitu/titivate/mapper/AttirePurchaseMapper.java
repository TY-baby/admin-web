package com.feitu.titivate.mapper;

import com.feitu.titivate.domain.AttirePurchase;

import java.util.List;

/**
 * 装扮购买记录Mapper接口
 *
 * @author feitu
 * @date 2023-10-12
 */
public interface AttirePurchaseMapper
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
     * 删除装扮购买记录
     *
     * @param id 装扮购买记录主键
     * @return 结果
     */
    public int deleteAttirePurchaseById(Long id);

    /**
     * 批量删除装扮购买记录
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteAttirePurchaseByIds(Long[] ids);
}
