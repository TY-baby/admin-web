package com.feitu.individuation.service.impl;

import java.time.LocalDateTime;
import java.util.List;

import com.feitu.common.utils.DateUtils;
import com.feitu.common.utils.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.feitu.individuation.mapper.IndividuationVipMapper;
import com.feitu.individuation.domain.IndividuationVip;
import com.feitu.individuation.service.IIndividuationVipService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

/**
 * vip管理Service业务层处理
 *
 * @author feitu
 * @date 2024-01-09
 */
@Service
public class IndividuationVipServiceImpl extends ServiceImpl<IndividuationVipMapper, IndividuationVip> implements IIndividuationVipService {
    @Autowired
    private IndividuationVipMapper individuationVipMapper;

    /**
     * 查询vip管理
     *
     * @param vipId vip管理主键
     * @return vip管理
     */
    @Override
    public IndividuationVip selectIndividuationVipByVipId(Long vipId) {
        return individuationVipMapper.selectIndividuationVipByVipId(vipId);
    }

    /**
     * 查询vip管理列表
     *
     * @param individuationVip vip管理
     * @return vip管理
     */
    @Override
    public List<IndividuationVip> selectIndividuationVipList(IndividuationVip individuationVip) {
        return individuationVipMapper.selectIndividuationVipList(individuationVip);
    }

    /**
     * 新增vip管理
     *
     * @param individuationVip vip管理
     * @return 结果
     */
    @Override
    public int insertIndividuationVip(IndividuationVip individuationVip) {
        individuationVip.setCreateTime(LocalDateTime.now());
        individuationVip.setCreateBy(SecurityUtils.getUserId());
        return individuationVipMapper.insertIndividuationVip(individuationVip);
    }

    /**
     * 修改vip管理
     *
     * @param individuationVip vip管理
     * @return 结果
     */
    @Override
    public int updateIndividuationVip(IndividuationVip individuationVip) {
        individuationVip.setUpdateTime(LocalDateTime.now());
        individuationVip.setUpdateBy(SecurityUtils.getUserId());
        return individuationVipMapper.updateIndividuationVip(individuationVip);
    }

    /**
     * 批量删除vip管理
     *
     * @param vipIds 需要删除的vip管理主键
     * @return 结果
     */
    @Override
    public int deleteIndividuationVipByVipIds(Long[] vipIds) {
        return individuationVipMapper.deleteIndividuationVipByVipIds(vipIds);
    }

    /**
     * 删除vip管理信息
     *
     * @param vipId vip管理主键
     * @return 结果
     */
    @Override
    public int deleteIndividuationVipByVipId(Long vipId) {
        return individuationVipMapper.deleteIndividuationVipByVipId(vipId);
    }
    /**
     * 获取一条数据
     */
    public IndividuationVip  findOne(Long vipId){
        return individuationVipMapper.findOne(vipId);
    }
}
