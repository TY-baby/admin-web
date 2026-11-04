package com.feitu.app.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feitu.app.domain.FeituUserAgreement;
import com.feitu.app.domain.dto.FeituUserAgreementDto;
import com.feitu.app.mapper.FeituUserAgreementMapper;
import com.feitu.app.service.IFeituUserAgreementService;
import com.feitu.common.utils.DateUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 用户协议Service业务层处理
 *
 * @author feitu
 * Date 2023-10-20
 */
@Service
public class FeituUserAgreementServiceImpl extends ServiceImpl<FeituUserAgreementMapper,FeituUserAgreement>
        implements IFeituUserAgreementService{

    /**
     * 查询用户协议
     *
     * @param id 用户协议主键
     * @return 用户协议
     */
    @Override
    public FeituUserAgreement selectFeituUserAgreementById(Long id) {
        return baseMapper.selectFeituUserAgreementById(id);
    }

    /**
     * 查询用户协议列表
     *
     * @param feituUserAgreement 用户协议
     * @return 用户协议
     */
    @Override
    public List<FeituUserAgreement> selectFeituUserAgreementList(FeituUserAgreement feituUserAgreement) {
        return baseMapper.selectFeituUserAgreementList(feituUserAgreement);
    }

    /**
     * 新增用户协议
     *
     * @param feituUserAgreement 用户协议
     * @return 结果
     */
    @Override
    public int insertFeituUserAgreement(FeituUserAgreement feituUserAgreement) {
        feituUserAgreement.setCreateTime(DateUtils.getNowDate());
        return baseMapper.insertFeituUserAgreement(feituUserAgreement);
    }

    /**
     * 修改用户协议
     *
     * @param feituUserAgreement 用户协议
     * @return 结果
     */
    @Override
    public int updateFeituUserAgreement(FeituUserAgreement feituUserAgreement) {
        return baseMapper.updateFeituUserAgreement(feituUserAgreement);
    }

    /**
     * 批量删除用户协议
     *
     * @param ids 需要删除的用户协议主键
     * @return 结果
     */
    @Override
    public int deleteFeituUserAgreementByIds(Long[] ids) {
        return baseMapper.deleteFeituUserAgreementByIds(ids);
    }

    /**
     * 删除用户协议信息
     *
     * @param id 用户协议主键
     * @return 结果
     */
    @Override
    public int deleteFeituUserAgreementById(Long id) {
        return baseMapper.deleteFeituUserAgreementById(id);
    }

    /***
     *	\* @param type 类型
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/11/23 10:25
     *  \* @Author Predator
     *  \* @Description
     *  \*  获取协议类型
     **/
    @Override
    public List<FeituUserAgreementDto> getType(Integer type) {
        return baseMapper.getType(type).stream().map(f->{
            FeituUserAgreementDto feituUserAgreementDto = new FeituUserAgreementDto();
            BeanUtils.copyProperties(f, feituUserAgreementDto,FeituUserAgreementDto.class);
            return feituUserAgreementDto;
        }).collect(Collectors.toList());
    }

    /**
     * @return com.feitu.common.core.domain.AjaxResult
     * @Date 2024/1/2 13:05
     * @Author Predator
     * @Description 获取协议列表
     **/
    @Override
    public List<FeituUserAgreementDto> getAgreement() {
        return list().stream().map(f->{
            FeituUserAgreementDto feituUserAgreementDto = new FeituUserAgreementDto();
//            BeanUtils.copyProperties(f, feituUserAgreementDto,FeituUserAgreementDto.class);
            feituUserAgreementDto.setAgreementType(f.getAgreementType());
            feituUserAgreementDto.setName(f.getName());
            return feituUserAgreementDto;
        }).collect(Collectors.toList());
    }
}
