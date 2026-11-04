package com.feitu.lottery.service;

import com.feitu.lottery.domain.GashDTO;
import com.feitu.lottery.domain.GashaponDTO;
import com.feitu.lottery.domain.GashaponVO;
import com.feitu.lottery.domain.GetBack;

import java.math.BigDecimal;
import java.util.List;

public interface IGashaponMachine {

    /**
     * 开始有之前判断redis中是否有数据
     * @return
     */
    public int isOpen(Long userId);

    /**
     * 点击页面开启倒计时
     * @return
     */
    public String startCountdown();

    /**
     * 获取当前剩余倒计时
     * @return
     */
    public int countdown();

    /**
     * 计算实际收益
     * @return
     */
    public BigDecimal screenUserPirze();

    /**
     * 测试开始游戏
     * @return
     */
    public List<GashaponVO> playGashapon();

    /**
     * 在60秒倒计时内玩家可以参与游戏
     * @param dto userId:用户id
     *            gashapon:玩家选择扭蛋的集合
     *            payment:玩家选择的游戏的价格(单次价格)
     *            roomId:房间id(当前在那个直播间玩的游戏)
     */
    Long getListByRedis(GashaponDTO dto);

    /**
     * 15秒开奖时间退出中奖结果判断
     * @param userId：用户id
     * @return
     */
//    GetBack afaterGetBatchNum(Long userId);

    /**
     * 60秒参与游戏时间段内中参与游戏情判断
     * @param userId：用户id
     * @return
     */
    GetBack beforeGetBatchNum(Long userId);

    /**
     * 新版扭蛋机参与游戏
     * @param userId:userId:用户id
     *                gashapon：玩家选择的扭蛋(单个)
     *                roomId：房间的id
     * @return
     */
    public int putInRedisBylist(Long userId);

    /**
     * 新版扭蛋开始游戏
     * @return
     */
    List<GashaponVO> openGashaponGame();

    int clearRedisGameInformation();

    GashaponVO selectGameResult(Long userId);

    /**
     * 获取扭蛋机白名单
     * @return
     */
    String getWhite();

    int saveGashapon(GashDTO gashDTO);
}
