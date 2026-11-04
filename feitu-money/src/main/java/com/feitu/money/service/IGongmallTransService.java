package com.feitu.money.service;

import java.util.List;
import com.feitu.money.domain.GongmallTrans;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * 工猫提现Service接口
 * 
 * @author feitu
 * @date 2023-12-28
 */
public interface IGongmallTransService extends IService<GongmallTrans>
{
    /**
     * 查询工猫提现
     * 
     * @param id 工猫提现主键
     * @return 工猫提现
     */
    public GongmallTrans selectGongmallTransById(Long id);

    /**
     * 查询工猫提现列表
     * 
     * @param gongmallTrans 工猫提现
     * @return 工猫提现集合
     */
    public List<GongmallTrans> selectGongmallTransList(GongmallTrans gongmallTrans);

    /**
     * 新增工猫提现
     * 
     * @param gongmallTrans 工猫提现
     * @return 结果
     */
    public int insertGongmallTrans(GongmallTrans gongmallTrans);

    /**
     * 修改工猫提现
     * 
     * @param gongmallTrans 工猫提现
     * @return 结果
     */
    public int updateGongmallTrans(GongmallTrans gongmallTrans);

    /**
     * 批量删除工猫提现
     * 
     * @param ids 需要删除的工猫提现主键集合
     * @return 结果
     */
    public int deleteGongmallTransByIds(Long[] ids);

    /**
     * 删除工猫提现信息
     * 
     * @param id 工猫提现主键
     * @return 结果
     */
    public int deleteGongmallTransById(Long id);
}
