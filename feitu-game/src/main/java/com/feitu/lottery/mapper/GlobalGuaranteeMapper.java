package com.feitu.lottery.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.feitu.lottery.domain.GlobalGuarantee;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;


/**
 * 扭蛋机全局保底Mapper接口
 *
 * @author feitu
 * @date 2024-01-23
 */
public interface GlobalGuaranteeMapper extends BaseMapper<GlobalGuarantee>
{
    int updateGlobal(@Param("bigDecimal") String bigDecimal);
    /**
     * 查询扭蛋机全局保底
     *
     * @param id 扭蛋机全局保底主键
     * @return 扭蛋机全局保底
     */
    public GlobalGuarantee selectGlobalGuaranteeById(Long id);

    int updateGlobalAdd(@Param("bigDecimal1") BigDecimal bigDecimal1);
}
