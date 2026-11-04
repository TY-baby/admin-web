package com.feitu.app.mapper;

import java.util.List;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.feitu.app.domain.FeituUserAgreement;
import com.feitu.app.domain.dto.FeituUserAgreementDto;

/**
 * 用户协议Mapper接口
 * 
 * @author feitu
 * @date 2023-10-20
 */
public interface FeituUserAgreementMapper extends BaseMapper<FeituUserAgreement>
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
     * 删除用户协议
     * 
     * @param id 用户协议主键
     * @return 结果
     */
    public int deleteFeituUserAgreementById(Long id);

    /**
     * 批量删除用户协议
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteFeituUserAgreementByIds(Long[] ids);

    /***
     *	\* @param type 类型
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/11/23 10:25
     *  \* @Author Predator
     *  \* @Description
     *  \*  获取协议类型
     **/
    List<FeituUserAgreement> getType(Integer type);

    /***
     *	\* @param dictType 协议类型
     *  \* @Date 2023/11/29 13:57
     *  \* @Author Predator
     *  \* @Description
     *  \*  修改协议类型后， 停用对应用户协议
     **/
    void updateFeituUserAgreementStatus(String dictValue);
}
