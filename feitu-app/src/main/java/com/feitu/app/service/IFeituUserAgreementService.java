package com.feitu.app.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.app.domain.FeituUserAgreement;
import com.feitu.app.domain.dto.FeituUserAgreementDto;

import java.util.List;

/**
 * 用户协议Service接口
 * 
 * @author feitu
 * @date 2023-10-20
 */
public interface IFeituUserAgreementService extends IService<FeituUserAgreement>
{
    /**
     * 查询用户协议
     * 
     * @param id 用户协议主键
     * @return 用户协议
     */
    public FeituUserAgreement selectFeituUserAgreementById(Long id);

    /**
     * 查询用户协议列表
     * 
     * @param feituUserAgreement 用户协议
     * @return 用户协议集合
     */
    public List<FeituUserAgreement> selectFeituUserAgreementList(FeituUserAgreement feituUserAgreement);

    /**
     * 新增用户协议
     * 
     * @param feituUserAgreement 用户协议
     * @return 结果
     */
    public int insertFeituUserAgreement(FeituUserAgreement feituUserAgreement);

    /**
     * 修改用户协议
     * 
     * @param feituUserAgreement 用户协议
     * @return 结果
     */
    public int updateFeituUserAgreement(FeituUserAgreement feituUserAgreement);

    /**
     * 批量删除用户协议
     * 
     * @param ids 需要删除的用户协议主键集合
     * @return 结果
     */
    public int deleteFeituUserAgreementByIds(Long[] ids);

    /**
     * 删除用户协议信息
     * 
     * @param id 用户协议主键
     * @return 结果
     */
    public int deleteFeituUserAgreementById(Long id);


    /***
     *	\* @param type 类型
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/11/23 10:25
     *  \* @Author Predator
     *  \* @Description
     *  \*  获取协议类型
     **/
    List<FeituUserAgreementDto> getType(Integer type);

    /**
     * @return com.feitu.common.core.domain.AjaxResult
     * @Date 2024/1/2 13:05
     * @Author Predator
     * @Description 获取协议列表
     **/
    List<FeituUserAgreementDto> getAgreement();
}
