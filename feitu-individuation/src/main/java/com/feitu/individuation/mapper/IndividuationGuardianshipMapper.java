package com.feitu.individuation.mapper;

import java.util.List;
import com.feitu.individuation.domain.IndividuationGuardianship;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * 青少年监护模式Mapper接口
 * 
 * @author LJ
 * @date 2024-01-04
 */
public interface IndividuationGuardianshipMapper extends BaseMapper<IndividuationGuardianship>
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
     * 删除青少年监护模式
     * 
     * @param guardianshipId 青少年监护模式主键
     * @return 结果
     */
    public int deleteIndividuationGuardianshipByGuardianshipId(Long guardianshipId);

    /**
     * 批量删除青少年监护模式
     * 
     * @param guardianshipIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteIndividuationGuardianshipByGuardianshipIds(Long[] guardianshipIds);
    /**
     * 关闭青少年监护模式
     *
     * @param userId
     * @return 结果
     */
    public int close(Long userId);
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
    public String getStatus(Long userId);
}
