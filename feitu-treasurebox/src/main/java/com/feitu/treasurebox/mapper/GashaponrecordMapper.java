package com.feitu.treasurebox.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.feitu.lottery.domain.GashaponVO;
import com.feitu.treasurebox.domain.Gashapon;
import com.feitu.treasurebox.domain.GashaponResultVO;
import com.feitu.treasurebox.domain.Gashaponrecord;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 扭蛋机抽奖记录Mapper接口
 *
 * @author feitu
 * @date 2023-11-22
 */
public interface GashaponrecordMapper extends BaseMapper<Gashaponrecord>
{
    /**
     * 查询扭蛋机抽奖记录
     * @param id 扭蛋机抽奖记录主键
     * @return 扭蛋机抽奖记录
     */
    public Gashaponrecord selectGashaponrecordById(Long id);

    /**
     * 查询扭蛋机抽奖记录列表
     * @param gashaponrecord 扭蛋机抽奖记录
     * @return 扭蛋机抽奖记录集合
     */
    public List<Gashaponrecord> selectGashaponrecordList(Gashaponrecord gashaponrecord);

    /** 11
     * 新增扭蛋机抽奖记录
     * @param gashaponrecord 扭蛋机抽奖记录
     * @return 结果
     */
    public int insertGashaponrecord(Gashaponrecord gashaponrecord);

    /**
     * 修改扭蛋机抽奖记录
     * @param gashaponrecord 扭蛋机抽奖记录
     * @return 结果
     */
    public int updateGashaponrecord(Gashaponrecord gashaponrecord);

    /**
     * 删除扭蛋机抽奖记录
     * @param id 扭蛋机抽奖记录主键
     * @return 结果
     */
    public int deleteGashaponrecordById(Long id);

    /**
     * 批量删除扭蛋机抽奖记录
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteGashaponrecordByIds(Long[] ids);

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
    List<Gashaponrecord> getListAll();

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
     * 根据用户id和批号修改用户参与游戏情况
     * @param userId 用户id
     * @param batchNum 批号
     * @return
     */
    Gashaponrecord updateGashaponByUserId(Long userId,String batchNum);

    /** 11
     * 根据批号和用户id查询当前用户参与当前游戏的情况
     * @param userId 用户id
     * @param batchNum 批号
     * @return
     */
    Gashaponrecord selectGashaponByUserId(@Param("userId") Long userId,@Param("batchNum") String batchNum);

    /**
     * 滚动历史中奖扭蛋展示
     * @return
     */
    List<Gashapon> gashaponrecordService();

    /**
     * 根据用户id和批号查询用户当期游戏参与情况
     * @param userId 用户id
     * @param batchNum 批号
     * @return
     */
    Gashaponrecord selectByUserId(Long userId, String batchNum);

    /**
     * 根据批号查询当前游戏所有参与用户的情况
     * @param snowBatchNum 批号
     * @return
     */
    List<Gashaponrecord> selectByBatchNum(String snowBatchNum);

    /**
     * 根据批号判断当前游戏是否有用户参与
     *
     * @param snowBatchNum 批号
     * @return
     */
    default Gashaponrecord selectByBatchNumAndUserId(String snowBatchNum) {
        return null;
    }

    /**
     * 根据用户id和批号查看当前用户是否参加过游戏
     * @param userId 用户id
     * @param snowBatchNum 批号
     * @return
     */
    Gashaponrecord findByUserIdAndBatchNum(Long userId, String snowBatchNum);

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

    /**
     * 最近的一条没被消费的数据
     * @param userId
     * @return
     */
    Gashaponrecord selectByRecently(Long userId);

    /**
     * 根据批号查询一条
     * @param snowBatchNum
     * @return
     */
    Gashaponrecord selectForBatchNum(String snowBatchNum);

    /**
     * 批量修改
     * @param recordsToUpdate
     */
    void batchUpdateGashaponrecords(List<Gashaponrecord> recordsToUpdate);

    /**
     * 删除数据库中批次号为null的数据
     */
    void deleteForNullData();

    Gashaponrecord selectByOneBatchNum(@Param("snowBatchNum") String snowBatchNum);

    List<Gashaponrecord> findList(Long userId);

    int updateGashaponrecords(Gashaponrecord gashaponrecord1);

    GashaponVO selectGashaponByUserIdPic(@Param("userId") Long l, @Param("snowBatchNum") String snowBatchNum);
}
