package com.feitu.lottery.controller;

import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.lottery.domain.KnapsackBoxDTO;
import com.feitu.lottery.domain.TresureboxDTO;
import com.feitu.lottery.service.IlotteryService;
import com.feitu.treasurebox.service.IBoxrecordService;
import com.feitu.treasurebox.service.ITreasureboxService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * 宝箱抽奖
 */
@RestController
@RequestMapping("/treasurebox/lottery")
@Api(value = "宝箱抽奖")
public class LotteryController extends BaseController {

    @Autowired
    private IlotteryService ilotteryService;
    @Autowired
    private IBoxrecordService iBoxrecordService;
    @Autowired
    private ITreasureboxService treasureboxService;

    /**
     * 抽奖接口
     *
     * @param tresureboxDTO:前端传来参数 userId:抽奖用户id
     *                             id:宝箱id
     *                             roomId:房间id
     *                             anchorId:主播id
     *                             debutLogId:开播id
     *                             roomType:房间类型
     *                             state:送礼方式
     *                             payMethod:支付方式
     *                             boxNum:宝箱个数
     * @return
     */
    @PostMapping("/getLottery")
    @ApiOperation(value = "宝箱抽奖")
//    @RepeatSubmit(interval = 500)
    public AjaxResult doDrawPrize(@Validated @RequestBody TresureboxDTO tresureboxDTO) {
        return success(ilotteryService.doDrawPrize(tresureboxDTO));
    }
    @PostMapping("/openknapsackLottery")
    @ApiOperation(value = "背包宝箱抽奖")
//    @RepeatSubmit(interval = 500)
    public AjaxResult doBoxKnapsack(@Validated @RequestBody KnapsackBoxDTO knapsackBoxDTO) {
        return toAjax(ilotteryService.doBoxKnapsack(knapsackBoxDTO));
    }
    @GetMapping("/boxResult")
    @ApiOperation(value = "抽奖结果")
//    @RepeatSubmit(interval = 500)
    public AjaxResult boxResult() {
        return success(ilotteryService.boxResult());
    }


    @GetMapping("/getKnapsackLotteryList")
    @ApiOperation(value = "背包宝箱")
//    @RepeatSubmit(interval = 500)
    public AjaxResult getKnapsackLotteryList() {
        return success(ilotteryService.getKnapsackLotteryList());
    }





    /**
     * 用户宝箱抽奖记录查询
     *
     * @param userId 用户id
     * @return
     */
    @GetMapping("/getBoxrecord/{userId}")
    @ApiOperation(value = "用户宝箱抽奖记录查询")
    public TableDataInfo getBoxrecord(@PathVariable("userId") Long userId) {
        startPage();
        return getDataTable(iBoxrecordService.getBoxrecord(userId));
    }

    /**
     * 获取所有宝箱
     *
     * @return
     */
    @GetMapping("/getTreasurebox")
    @ApiOperation(value = "获取所有宝箱")
    public TableDataInfo getTreasurebox() {
        startPage();
        return getDataTable(treasureboxService.getTreasurebox());
    }

    /**
     * 根据当前宝箱id查询宝箱中的所有礼物
     *
     * @param boxId 宝箱id
     * @return
     */
    @GetMapping("/getboxGift/{boxId}")
    @ApiOperation(value = "查询当前宝箱中所有礼物")
    public TableDataInfo getboxGift(@PathVariable("boxId") Long boxId) {
        startPage();
        return getDataTable(treasureboxService.getboxGift(boxId));
    }

    /**
     * 查询从当天凌晨0点起到发起请求的时间的所有中奖记录
     *
     * @return
     */
    @GetMapping("/getWinRecord")
    @ApiOperation(value = "查询当天所有用户的中奖记录")
    public TableDataInfo getWinRecord() {
        return getDataTable(treasureboxService.getWinRecord());
    }

    /**
     * 接口作废
     * 根据宝箱id查询每种礼物的百分比
     *
     * @param boxId
     * @return
     */
    @GetMapping("/getBoxPercentage/{boxId}")
    @ApiOperation(value = "获取每种礼物的百分比")
    public TableDataInfo getBoxPercentage(@PathVariable("boxId") Long boxId) {
        return getDataTable(treasureboxService.getBoxPercentage(boxId));
    }

}
