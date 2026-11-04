package com.feitu.noble.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.noble.domain.NobleMyPurchase;
import com.feitu.noble.domain.form.UserNobleForm;

import java.util.List;

/**
 * 拥有的贵族Service接口
 *
 * @author feitu
 * @date 2023-12-14
 */
public interface INobleMyPurchaseService extends IService<NobleMyPurchase>
{
    /**
     * 查询拥有的贵族
     *
     * @param id 拥有的贵族主键
     * @return 拥有的贵族
     */
    public NobleMyPurchase selectNobleMyPurchaseById(Long id);

    /**
     * 查询拥有的贵族列表
     *
     * @param nobleMyPurchase 拥有的贵族
     * @return 拥有的贵族集合
     */
    public List<NobleMyPurchase> selectNobleMyPurchaseList(NobleMyPurchase nobleMyPurchase);

    /**
     * 新增拥有的贵族
     *
     * @param nobleMyPurchase 拥有的贵族
     * @return 结果
     */
    public int insertNobleMyPurchase(NobleMyPurchase nobleMyPurchase);

    /**
     * 修改拥有的贵族
     *
     * @param nobleMyPurchase 拥有的贵族
     * @return 结果
     */
    public int updateNobleMyPurchase(NobleMyPurchase nobleMyPurchase);

    /**
     * 批量删除拥有的贵族
     *
     * @param ids 需要删除的拥有的贵族主键集合
     * @return 结果
     */
    public int deleteNobleMyPurchaseByIds(Long[] ids);

    /**
     * 删除拥有的贵族信息
     *
     * @param id 拥有的贵族主键
     * @return 结果
     */
    public int deleteNobleMyPurchaseById(Long id);

    List<NobleMyPurchase> selectNobleMyPurchaseFindIds(Long userId);

    int updateNobleMyPurchaseList(Long userId,Long id);

    NobleMyPurchase selectNobleMyPurchase(Long userId,Integer useStatus,Integer isDelete);

    int updateByUserId(NobleMyPurchase nobleMyPurchase3);

    /**
     * 用户拥有的贵族
     * @param userId
     * @return
     */
    List<UserNobleForm> selectUserNoble(Long userId);
}
