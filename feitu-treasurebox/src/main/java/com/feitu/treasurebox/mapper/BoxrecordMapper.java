package com.feitu.treasurebox.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.feitu.treasurebox.domain.Boxrecord;
import com.feitu.treasurebox.domain.TreasureboxResultVO;

import java.util.List;

/**
 * 抽奖记录Mapper接口
 *
 * @author feitu
 * @date 2023-11-03
 */
public interface BoxrecordMapper extends BaseMapper<Boxrecord>
{
    /**
     * 查询抽奖记录
     *
     * @param id 抽奖记录主键
     * @return 抽奖记录
     */
    public Boxrecord selectBoxrecordById(Long id);

    /**
     * 查询抽奖记录列表
     *
     * @param boxrecord 抽奖记录
     * @return 抽奖记录集合
     */
    public List<Boxrecord> selectBoxrecordList(Boxrecord boxrecord);

    /**
     * 新增抽奖记录
     *
     * @param boxrecord 抽奖记录
     * @return 结果
     */
    public int insertBoxrecord(Boxrecord boxrecord);

    /**
     * 修改抽奖记录
     *
     * @param boxrecord 抽奖记录
     * @return 结果
     */
    public int updateBoxrecord(Boxrecord boxrecord);

    /**
     * 删除抽奖记录
     *
     * @param id 抽奖记录主键
     * @return 结果
     */
    public int deleteBoxrecordById(Long id);

    /**
     * 批量删除抽奖记录
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBoxrecordByIds(Long[] ids);

    /**
     * 用户宝箱抽奖记录查询
     * @return
     */
    List<Boxrecord> getBoxrecord(Long userId);

    // TODO 根据用户id查询记录，待用
    Boxrecord selectBoxrecordByUserId(Long userId);

    /**
     * 宝箱抽奖历史记录营收比
     * @return
     */
    TreasureboxResultVO treasureboxRevenueRatioHistory();

    /**
     * 宝箱抽奖今日记录营收比
     * @return
     */
    TreasureboxResultVO treasureboxRevenueRatioNow();

}
