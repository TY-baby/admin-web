package com.feitu.individuation.service;

import java.util.List;

import com.feitu.common.annotation.Log;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.enums.BusinessType;
import com.feitu.individuation.domain.IndividuationGuardianship;
import com.baomidou.mybatisplus.extension.service.IService;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * 青少年监护模式Service接口
 * 
 * @author LJ
 * @date 2024-01-04
 */
public interface IIndividuationGuardianshipService extends IService<IndividuationGuardianship>
{
    /**
     * 查询青少年监护模式
     * 
     * @param guardianshipId 青少年监护模式主键
     * @return 青少年监护模式
     */
    public IndividuationGuardianship selectIndividuationGuardianshipByGuardianshipId(Long guardianshipId);

    /**
     * 查询青少年监护模式列表
     * 
     * @param individuationGuardianship 青少年监护模式
     * @return 青少年监护模式集合
     */
    public List<IndividuationGuardianship> selectIndividuationGuardianshipList(IndividuationGuardianship individuationGuardianship);

    /**
     * 新增青少年监护模式
     * 
     * @param individuationGuardianship 青少年监护模式
     * @return 结果
     */
    public int insertIndividuationGuardianship(IndividuationGuardianship individuationGuardianship);

    /**
     * 修改青少年监护模式
     * 
     * @param individuationGuardianship 青少年监护模式
     * @return 结果
     */
    public int updateIndividuationGuardianship(IndividuationGuardianship individuationGuardianship);

    /**
     * 批量删除青少年监护模式
     * 
     * @param guardianshipIds 需要删除的青少年监护模式主键集合
     * @return 结果
     */
    public int deleteIndividuationGuardianshipByGuardianshipIds(Long[] guardianshipIds);

    /**
     * 删除青少年监护模式信息
     * 
     * @param guardianshipId 青少年监护模式主键
     * @return 结果
     */
    public int deleteIndividuationGuardianshipByGuardianshipId(Long guardianshipId);
    /**
     * 关闭青少年监护模式
     *
     * @param password
     * @return 结果
     */
    public int close(String password);
    /**
     * 根据用户id查看青少年模式状态
     * @return 状态
     */
    public String findByUserId(Long userId);
    /**
     * 用户登录时调用接口
     * @return 状态
     */
    public String loginByUserId(Long userId);
    /**
     * 上线40分钟需重新输入监护密码
     */
    public int again(IndividuationGuardianship individuationGuardianship);
    /**
     * 修改状态
     */
    public int saveStatus(IndividuationGuardianship individuationGuardianship);
    /**
     * 获取当前用户是否开启青少年模式
     */
    String getStatus();
}
