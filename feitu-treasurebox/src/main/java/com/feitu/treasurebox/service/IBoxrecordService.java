package com.feitu.treasurebox.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.treasurebox.domain.Boxrecord;
import com.feitu.treasurebox.domain.TreasureboxResultVO;

import java.util.List;

/**
 * 抽奖记录Service接口
 *
 * @author feitu
 * @date 2023-11-03
 */
public interface IBoxrecordService extends IService<Boxrecord>
{
    /**
     * 查询抽奖记录
     * @param id 抽奖记录主键
     * @return 抽奖记录
     */
    public Boxrecord selectBoxrecordById(Long id);

    /**
     * 查询抽奖记录列表
     * @param boxrecord 抽奖记录
     * @return 抽奖记录集合
     */
    public List<Boxrecord> selectBoxrecordList(Boxrecord boxrecord);

    /**
     * 新增抽奖记录
     * @param boxrecord 抽奖记录
     * @return 结果
     */
    public int insertBoxrecord(Boxrecord boxrecord);

    /**
     * 修改抽奖记录
     * @param boxrecord 抽奖记录
     * @return 结果
     */
    public int updateBoxrecord(Boxrecord boxrecord);

    /**
     * 批量删除抽奖记录
     * @param ids 需要删除的抽奖记录主键集合
     * @return 结果
     */
    public int deleteBoxrecordByIds(Long[] ids);

    /**
     * 删除抽奖记录信息
     * @param id 抽奖记录主键
     * @return 结果
     */
    public int deleteBoxrecordById(Long id);

    /**
     * 用户宝箱抽奖记录查询
     * @param userId 用户id
     * @return
     */
    List<Boxrecord> getBoxrecord(Long userId);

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
