package com.feitu.treasurebox.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.lottery.domain.GashaopnRecordDTO;
import com.feitu.treasurebox.domain.Gashapon;
import com.feitu.treasurebox.domain.GashaponResultVO;
import com.feitu.treasurebox.domain.Gashaponrecord;

import java.util.List;

/**
 * 扭蛋机抽奖记录Service接口
 *
 * @author feitu
 * @date 2023-11-22
 */
public interface IGashaponrecordService extends IService<Gashaponrecord>
{
    /**
     * 查询扭蛋机抽奖记录
     *
     * @param id 扭蛋机抽奖记录主键
     * @return 扭蛋机抽奖记录
     */
    public Gashaponrecord selectGashaponrecordById(Long id);

    /**
     * 查询扭蛋机抽奖记录列表
     *
     * @param gashaponrecord 扭蛋机抽奖记录
     * @return 扭蛋机抽奖记录集合
     */
    public List<Gashaponrecord> selectGashaponrecordList(Gashaponrecord gashaponrecord);

    /**
     * 新增扭蛋机抽奖记录
     *
     * @param gashaponrecord 扭蛋机抽奖记录
     * @return 结果
     */
    public int insertGashaponrecord(Gashaponrecord gashaponrecord);

    /**
     * 修改扭蛋机抽奖记录
     *
     * @param gashaponrecord 扭蛋机抽奖记录
     * @return 结果
     */
    public int updateGashaponrecord(Gashaponrecord gashaponrecord);

    /**
     * 批量删除扭蛋机抽奖记录
     *
     * @param ids 需要删除的扭蛋机抽奖记录主键集合
     * @return 结果
     */
    public int deleteGashaponrecordByIds(Long[] ids);

    /**
     * 删除扭蛋机抽奖记录信息
     *
     * @param id 扭蛋机抽奖记录主键
     * @return 结果
     */
    public int deleteGashaponrecordById(Long id);

    /**
     * 根据房间id查询游戏记录
     * @param roomId
     * @return
     */
    List<Gashaponrecord> getListByRoomId(Long roomId);

    /**
     * 查询用户的所有游戏记录
     * @param userId
     * @return
     */
    List<Gashaponrecord> getListByUserId(Long userId);

    /**
     * 查询所有用户的中奖记录
     * @return
     */
    List<GashaopnRecordDTO> getListAll();

    /**
     * 根据批号和用户id查询当前玩家的中奖记录
     * @param userId 用户id
     * @param batchNum 批号
     * @return
     */
    Gashaponrecord getUserWinInformation(Long userId, String batchNum);

    /**
     * 根据批号查询所有中奖信息
     * @param batchNum 批号
     * @return
     */
    List<Gashaponrecord> getByBatchNum(String batchNum);

    /**
     * 滚动历史中奖扭蛋展示
     * @return
     */
    List<Gashapon> gashaponrecordService();

    /**
     * 查询扭蛋机历史记录营收比
     * @return
     */
    GashaponResultVO gashaponRevenueRatioHistory();

    /**
     * 查询扭蛋机今日记录营收比
     * @return
     */
    GashaponResultVO gashaponRevenueRatioNow();


}
