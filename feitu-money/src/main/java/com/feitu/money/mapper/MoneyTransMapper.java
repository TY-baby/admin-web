package com.feitu.money.mapper;

import java.util.List;
import cn.hutool.core.date.DateTime;
import com.feitu.money.domain.MoneyTrans;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

/**
 * moneyTransMapper接口
 * 
 * @author feitu
 * @date 2024-01-31
 */
public interface MoneyTransMapper extends BaseMapper<MoneyTrans>
{
    /**
     * 查询moneyTrans
     * 
     * @param id moneyTrans主键
     * @return moneyTrans
     */
    public MoneyTrans selectMoneyTransById(Long id);

    /**
     * 查询moneyTrans列表
     * 
     * @param moneyTrans moneyTrans
     * @return moneyTrans集合
     */
    public List<MoneyTrans> selectMoneyTransList(MoneyTrans moneyTrans);

    /**
     * 新增moneyTrans
     * 
     * @param moneyTrans moneyTrans
     * @return 结果
     */
    public int insertMoneyTrans(MoneyTrans moneyTrans);

    /**
     * 修改moneyTrans
     * 
     * @param moneyTrans moneyTrans
     * @return 结果
     */
    public int updateMoneyTrans(MoneyTrans moneyTrans);

    /**
     * 删除moneyTrans
     * 
     * @param id moneyTrans主键
     * @return 结果
     */
    public int deleteMoneyTransById(Long id);

    /**
     * 批量删除moneyTrans
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMoneyTransByIds(Long[] ids);

    /**
     * @param anchorId description 主播id
     * @param startTime description 当天开始时间
     * @param endTime description 结束时间
     * @return java.util.List<com.feitu.money.domain.MoneyTrans>
     * @Date 2024/2/15 13:33
     * @Author Predator
     * @Description 查询主播某个时间段内 体现金额
     **/
    List<MoneyTrans> selectSumDayAmount(@Param("anchorId") Long anchorId,
                                        @Param("startTime")DateTime startTime,
                                        @Param("endTime")DateTime endTime);
}
