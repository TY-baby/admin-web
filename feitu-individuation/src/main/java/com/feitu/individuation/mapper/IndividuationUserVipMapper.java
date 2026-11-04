package com.feitu.individuation.mapper;

import java.util.List;

import com.feitu.common.core.domain.AjaxResult;
import com.feitu.individuation.domain.IndividuationUserVip;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * vip购买记录Mapper接口
 *
 * @author feitu
 * @date 2024-01-09
 */
public interface IndividuationUserVipMapper extends BaseMapper<IndividuationUserVip>
{
    /**
     * 查询vip购买记录
     *
     * @param userVipId vip购买记录主键
     * @return vip购买记录
     */
    public IndividuationUserVip selectIndividuationUserVipByUserVipId(Long userVipId);

    /**
     * 查询vip购买记录列表
     *
     * @param individuationUserVip vip购买记录
     * @return vip购买记录集合
     */
    public List<IndividuationUserVip> selectIndividuationUserVipList(IndividuationUserVip individuationUserVip);

    /**
     * 新增vip购买记录
     *
     * @param individuationUserVip vip购买记录
     * @return 结果
     */
    public int insertIndividuationUserVip(IndividuationUserVip individuationUserVip);

    /**
     * 修改vip购买记录
     *
     * @param individuationUserVip vip购买记录
     * @return 结果
     */
    public int updateIndividuationUserVip(IndividuationUserVip individuationUserVip);

    /**
     * 删除vip购买记录
     *
     * @param userVipId vip购买记录主键
     * @return 结果
     */
    public int deleteIndividuationUserVipByUserVipId(Long userVipId);

    /**
     * 批量删除vip购买记录
     *
     * @param userVipIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteIndividuationUserVipByUserVipIds(Long[] userVipIds);
    /**
     * 定时清理过期vip
     *
     */
    public int jobUserVip();
    /**
     * 开启关闭无痕模式
     */
    public int vipSwitch(Long  userId);
    /**
     * 判断当前用户是不是vip
     */
    public IndividuationUserVip checkNowUserId(Long UserId);

    String findSwitchStatus(String string);
    /**
     * 开启关闭无痕模式
     */

}
