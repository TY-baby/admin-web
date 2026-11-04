package com.feitu.treasurebox.mapper;

import java.math.BigDecimal;
import java.util.List;
import com.feitu.treasurebox.domain.GlobalGuarantee;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

/**
 * 扭蛋机全局保底Mapper接口
 *
 * @author feitu
 * @date 2024-01-23
 */
public interface GlobalGuaranteeMapper extends BaseMapper<GlobalGuarantee>
{
    /**
     * 查询扭蛋机全局保底
     *
     * @param id 扭蛋机全局保底主键
     * @return 扭蛋机全局保底
     */
    public GlobalGuarantee selectGlobalGuaranteeById(Long id);

    /**
     * 查询扭蛋机全局保底列表
     *
     * @param globalGuarantee 扭蛋机全局保底
     * @return 扭蛋机全局保底集合
     */
    public List<GlobalGuarantee> selectGlobalGuaranteeList(GlobalGuarantee globalGuarantee);

    /**
     * 新增扭蛋机全局保底
     *
     * @param globalGuarantee 扭蛋机全局保底
     * @return 结果
     */
    public int insertGlobalGuarantee(GlobalGuarantee globalGuarantee);
    public int insertGlobalGuaranteeNow(GlobalGuarantee globalGuarantee);

    /**
     * 修改扭蛋机全局保底
     *
     * @param globalGuarantee 扭蛋机全局保底
     * @return 结果
     */
    public int updateGlobalGuarantee(GlobalGuarantee globalGuarantee);

    /**
     * 删除扭蛋机全局保底
     *
     * @param id 扭蛋机全局保底主键
     * @return 结果
     */
    public int deleteGlobalGuaranteeById(Long id);

    /**
     * 批量删除扭蛋机全局保底
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteGlobalGuaranteeByIds(Long[] ids);

    public String getWhite();

    int updateGlobal(@Param("bigDecimal") String bigDecimal);

    int updateGlobalAdd(@Param("bigDecimal1") BigDecimal bigDecimal1);
}
