package com.feitu.noble.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.noble.domain.NobleMyPurchase;
import com.feitu.noble.domain.NobleNoble;

import java.util.List;
import java.util.Map;

/**
 * 贵族Service接口
 *
 * @author feitu
 * @date 2023-11-03
 */
public interface INobleNobleService extends IService<NobleNoble>
{
    /**
     * 查询贵族
     *
     * @param nobleId 贵族主键
     * @return 贵族
     */
    public NobleNoble selectNobleNobleByNobleId(Long nobleId);

    /**
     * 查询贵族列表
     *
     * @param nobleNoble 贵族
     * @return 贵族集合
     */
    public List<NobleNoble> selectNobleNobleList(NobleNoble nobleNoble);

    /**
     * 新增贵族
     *
     * @param nobleNoble 贵族
     * @return 结果
     */
    public int insertNobleNoble(NobleNoble nobleNoble);

    /**
     * 修改贵族
     *
     * @param nobleNoble 贵族
     * @return 结果
     */
    public int updateNobleNoble(NobleNoble nobleNoble);

    /**
     * 批量删除贵族
     *
     * @param nobleIds 需要删除的贵族主键集合
     * @return 结果
     */
    public int deleteNobleNobleByNobleIds(Long[] nobleIds);

    /**
     * 删除贵族信息
     *
     * @param nobleId 贵族主键
     * @return 结果
     */
    public int deleteNobleNobleByNobleId(Long nobleId);

    int purchaseNoble(Long nobleId);

    /**
     * app展示
     * @return
     */
    Map<Integer, NobleMyPurchase> userNoble(Long userId);
    /**
     * 贵族列表list
     * @return
     */
    List<NobleNoble> getNobleList();

    /***
     *	\* @return java.lang.String
     *  \* @Date 2023/12/22 11:43
     *  \* @Author Predator
     *  \* @Description
     *  \*  获取自己贵族特效
     **/
    NobleNoble getNode();

    /**
     * 查询贵族特权
     * @return
     */
    NobleNoble getNoble();
}
