package com.feitu.lottery.service;

import com.feitu.lottery.domain.BoxGiftDTO;
import com.feitu.lottery.domain.KnapsackBoxDTO;
import com.feitu.lottery.domain.KnapsackLottery;
import com.feitu.lottery.domain.TresureboxDTO;
import com.feitu.treasurebox.domain.BoxVO;

import java.util.List;
import java.util.Map;

/**
 * 宝箱抽奖
 */
public interface IlotteryService {

    /**
     * 宝箱奖池初始化
     * @param id 宝箱id
     */
    public void initializePrizePool(Long id);

    /**
     * 抽奖接口
     * @param tresureboxDTO:前端传来参数
     *                     userId:抽奖用户id
     *                     id:宝箱id
     *                     roomId:房间id
     *                     anchorId:主播id
     *                     debutLogId:开播id
     *                     roomType:房间类型
     *                     state:送礼方式
     *                     payMethod:支付方式
 *                         boxNum:宝箱个数
     * @return
     */
    BoxGiftDTO doDrawPrize(TresureboxDTO tresureboxDTO);

    int doBoxKnapsack(KnapsackBoxDTO knapsackBoxDTO);

    Map<String,Object> getKnapsackLotteryList();

    List<BoxVO> boxResult();
}
