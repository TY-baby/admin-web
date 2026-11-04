package com.feitu.individuation.service;

import java.util.List;

import com.feitu.common.annotation.Log;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.enums.BusinessType;
import com.feitu.individuation.domain.IndividuationUserVip;
import com.baomidou.mybatisplus.extension.service.IService;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * vip购买记录Service接口
 * 
 * @author feitu
 * @date 2024-01-09
 */
public interface IIndividuationUserVipService extends IService<IndividuationUserVip>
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
     * 批量删除vip购买记录
     * 
     * @param userVipIds 需要删除的vip购买记录主键集合
     * @return 结果
     */
    public int deleteIndividuationUserVipByUserVipIds(Long[] userVipIds);

    /**
     * 删除vip购买记录信息
     * 
     * @param userVipId vip购买记录主键
     * @return 结果
     */
    public int deleteIndividuationUserVipByUserVipId(Long userVipId);
    /**
     * 定时清理过期vip
     *
     */
    public int jobUserVip();
    /**
     * 开启关闭无痕模式
     */
    public int vipSwitch();
    /**
     * 判断当前用户是不是vip
     */
    public IndividuationUserVip checkNowUserId();
    /**
     * 开启关闭无痕模式
     */
    public Boolean findSwitchStatus();
}
