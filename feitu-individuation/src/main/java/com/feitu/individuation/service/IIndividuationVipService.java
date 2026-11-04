package com.feitu.individuation.service;

import java.util.List;
import com.feitu.individuation.domain.IndividuationVip;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * vip管理Service接口
 * 
 * @author feitu
 * @date 2024-01-09
 */
public interface IIndividuationVipService extends IService<IndividuationVip>
{
    /**
     * 查询vip管理
     * 
     * @param vipId vip管理主键
     * @return vip管理
     */
    public IndividuationVip selectIndividuationVipByVipId(Long vipId);

    /**
     * 查询vip管理列表
     * 
     * @param individuationVip vip管理
     * @return vip管理集合
     */
    public List<IndividuationVip> selectIndividuationVipList(IndividuationVip individuationVip);

    /**
     * 新增vip管理
     * 
     * @param individuationVip vip管理
     * @return 结果
     */
    public int insertIndividuationVip(IndividuationVip individuationVip);

    /**
     * 修改vip管理
     * 
     * @param individuationVip vip管理
     * @return 结果
     */
    public int updateIndividuationVip(IndividuationVip individuationVip);

    /**
     * 批量删除vip管理
     * 
     * @param vipIds 需要删除的vip管理主键集合
     * @return 结果
     */
    public int deleteIndividuationVipByVipIds(Long[] vipIds);

    /**
     * 删除vip管理信息
     * 
     * @param vipId vip管理主键
     * @return 结果
     */
    public int deleteIndividuationVipByVipId(Long vipId);
    /**
     * 获取一条数据
     */
    public IndividuationVip  findOne(Long vipId);
}
