package com.feitu.lottery.controller;

import com.feitu.common.annotation.RepeatSubmit;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.lottery.domain.GashDTO;
import com.feitu.lottery.domain.GashaponDTO;
import com.feitu.lottery.service.IGashaponMachine;
import com.feitu.treasurebox.service.IGashaponService;
import com.feitu.treasurebox.service.IGashaponrecordService;
import com.github.pagehelper.PageHelper;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


/**
 * 扭蛋机
 */
@RestController
@RequestMapping("/treasurebox/gashapon")
@Api(value = "扭蛋机")
public class GashaponMachinelController extends BaseController {

    @Autowired
    private IGashaponMachine gashaponMachine;
    @Autowired
    private IGashaponService getAllGashapon;
    @Autowired
    private IGashaponrecordService gashaponrecordService;

    /**
     * 查询所有用户的中奖记录
     *
     * @return
     */
    @GetMapping("/getListAll")
    @ApiOperation(value = "查询所有中奖记录")
    public TableDataInfo getListAll(@RequestParam("pageNum") int pageNum, @RequestParam("pageSize") int pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        return getDataTable(gashaponrecordService.getListAll());
    }

    /**
     * 根据批号查询所有中奖信息
     *
     * @param batchNum 批号
     * @return
     */
    @GetMapping("/getByBatchNum/{batchNumber}")
    @ApiOperation(value = "根据批号查询所有中奖了信息")
    public TableDataInfo getByBatchNum(@PathVariable("batchNumber") String batchNum) {
//        startPage();
        return getDataTable(gashaponrecordService.getByBatchNum(batchNum));
    }

    /**
     * 获取扭蛋
     *
     * @return
     */
    @GetMapping("/selectAll")
    @ApiOperation(value = "获取所有扭蛋")
    public AjaxResult selectAll(String userId) {
        return success(getAllGashapon.selectAll(userId));
    }

    /**
     * 测试开始游戏
     *
     * @return
     */
    @PostMapping("/playGashapon")
    @ApiOperation(value = "开始游戏")
    public TableDataInfo playGashapon() {
        return getDataTable(gashaponMachine.playGashapon());
    }

    /**
     * 在60秒倒计时内玩家可以参与游戏
     *
     * @param dto userId:用户id
     *            gashapon:玩家选择扭蛋的集合
     *            payment:玩家选择的游戏的价格(单次价格)
     *            roomId:房间id(当前在那个直播间玩的游戏)
     */
    @PostMapping("/getListByRedis")
    @ApiOperation(value = "玩家参与游戏")
    @RepeatSubmit(interval = 500)
    public AjaxResult getListByRedis(@RequestBody GashaponDTO dto) {
        return success(gashaponMachine.getListByRedis(dto));
    }

    /**
     * 开始75秒的倒计时
     */
    @GetMapping("/startCountdown")
    @ApiOperation(value = "开始75秒倒计时")
    public AjaxResult startCountdown() {
        return success(gashaponMachine.startCountdown());
    }

    /**
     * 获取当前倒计时
     *
     * @return
     */
    @GetMapping("/countdown")
    @ApiOperation(value = "获取当前倒计时")
    public AjaxResult countdown() {
        return success(gashaponMachine.countdown());
    }

    /**
     * 根据批号和用户id查询当前玩家的中奖记录
     *
     * @param userId   用户id
     * @param batchNum 批号
     * @return
     */
    @GetMapping("/getUserWinInformation")
    @ApiOperation(value = "根据用户id和批号查询当前玩家的中奖记录")
    public AjaxResult getUserWinInformation(@RequestParam("userId") Long userId, @RequestParam("batchNum") String batchNum) {
        return success(gashaponrecordService.getUserWinInformation(userId, batchNum));
    }

    /**
     * 查看redis中是否有数据
     *
     * @param userId：用户id
     * @return
     */
    @GetMapping("/isOpen/{userId}")
    @ApiOperation(value = "查看redis中是否有数据")
    public AjaxResult isOpen(@PathVariable Long userId) {
        return success(gashaponMachine.isOpen(userId));
    }

    /**
     * 滚动历史中奖扭蛋展示
     *
     * @return
     */
    @GetMapping("/getHistoryLucklyGashapon")
    @ApiOperation(value = "历史中奖扭蛋展示")
    public TableDataInfo getHistoryLucklyGashapon() {
        return getDataTable(gashaponrecordService.gashaponrecordService());
    }

    /**
     * 15秒开奖时间退出中奖结果判断
     *
     * @param userId：用户id
     * @return
     */
//    @GetMapping("/afaterGetBatchNum/{userId}")
//    @ApiOperation(value = "15秒-根据userId判断是否参加过")
//    public AjaxResult afaterGetBatchNum(@PathVariable Long userId) {
//        return success(gashaponMachine.afaterGetBatchNum(userId));
//    }

    /**
     * 60秒参与游戏时间段内中参与游戏情判断
     *
     * @param userId：用户id
     * @return
     */
    @GetMapping("/beforeGetBatchNum/{userId}")
    @ApiOperation(value = "60秒-根据userId判断是否参加过")
    public AjaxResult beforeGetBatchNum(@PathVariable Long userId) {
        return success(gashaponMachine.beforeGetBatchNum(userId));
    }

    /**
     * 新版扭蛋机参与游戏
     * @param userId:userId:用户id
     *                gashapon：玩家选择的扭蛋(单个)
     *                roomId：房间的id
     * @return
     */
    @PostMapping("/putInRedisBylist/{userId}")
    @ApiOperation(value = "参与扭蛋游戏")
//    @RepeatSubmit(interval = 500)
    public AjaxResult putInRedisBylist(@PathVariable("userId") Long userId){
        return toAjax(gashaponMachine.putInRedisBylist(userId));
    }


    /**
     * 新版扭蛋开始游戏
     * @return
     */
//    @PostMapping("/openGashaponGame")
//    @ApiOperation(value = "开始扭蛋机游戏")
//    public TableDataInfo openGashaponGame(){
//        return getDataTable(gashaponMachine.openGashaponGame());
//    }

    @PostMapping("/clearRedisGameInformation")
    @ApiOperation(value = "新版扭蛋机清理意外推出用户")
    public AjaxResult clearRedisGameInformation(){
        return success(gashaponMachine.clearRedisGameInformation());
    }

    @GetMapping("/selectGameResult/{userId}")
    @ApiOperation(value = "查询结果")
    public AjaxResult selectGameResult(@PathVariable("userId") Long userId){
        return success(gashaponMachine.selectGameResult(userId));
    }

    @GetMapping("/screenUserPirze")
    public AjaxResult screenUserPirze(){
        return success(gashaponMachine.screenUserPirze());
    }

    @PostMapping("/saveGashapon")
    public AjaxResult saveGashapon(@RequestBody GashDTO gashDTO){
        return toAjax(gashaponMachine.saveGashapon(gashDTO));
    }

}
