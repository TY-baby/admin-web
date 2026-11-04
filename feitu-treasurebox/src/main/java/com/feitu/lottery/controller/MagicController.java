package com.feitu.lottery.controller;

import com.feitu.common.annotation.RepeatSubmit;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.lottery.domain.MagicParmVO;
import com.feitu.lottery.service.IMagicService;
import com.feitu.treasurebox.domain.Magicrecord;
import com.feitu.treasurebox.service.IMagicrecordService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 塔罗牌
 */
@RestController
@RequestMapping("/treasurebox/magic")
@Api(value = "塔罗牌玩法")
public class MagicController extends BaseController {

    @Autowired
    private IMagicService imagicService;
    @Autowired
    private IMagicrecordService magicrecordService;

    /**
     * 塔罗牌10抽
     * @param magicParmVO:前端传来参数
     *                   ids:前端传来牌面的id集合
     *                   liveRoomId:房间id
     *                   anchorId:主播id
     * @return
     */
    @ApiOperation(value = "塔罗牌10抽")
    @PostMapping("/getMagic10")
    @RepeatSubmit(interval = 500)
    public AjaxResult MagicGame10(@RequestBody MagicParmVO magicParmVO) {
        return success(imagicService.startGame10(magicParmVO));
    }

    /**
     * 塔罗牌100抽
     * @param magicParmVO:前端传来参数
     *                    ids:前端传来牌面的id集合
     *                    liveRoomId:房间id
     *                    anchorId:主播id
     * @return
     */
    @ApiOperation(value = "塔罗牌100抽")
    @PostMapping("/getMagic100")
    @RepeatSubmit(interval = 500)
    public AjaxResult MagicGame100(@RequestBody MagicParmVO magicParmVO) {
        return success(imagicService.startGame100(magicParmVO));
    }

    /**
     * 塔罗牌1000抽
     * @param magicParmVO:前端传来参数
     *                    ids:前端传来牌面的id集合
     *                    liveRoomId:房间id
     *                    anchorId:主播id
     * @return
     */
    @ApiOperation(value = "塔罗牌1000抽")
    @PostMapping("/getMagic1000")
    @RepeatSubmit(interval = 500)
    public AjaxResult MagicGame1000(@RequestBody MagicParmVO magicParmVO) {
            return success(imagicService.startGame1000(magicParmVO));
    }

    /**
     * 塔罗牌用户抽奖记录查询
     * @param userId:用户id
     * @return
     */
    @ApiOperation(value = "塔罗牌用户抽奖记录查询")
    @GetMapping("/getMagicrecord/{userId}")
    public TableDataInfo getMagicrecord(@PathVariable("userId") Long userId) {
        // 使用分页参数初始化分页
//        startPage(pageNum, pageSize);
//        @RequestParam("pageNum") int pageNum,
//        @RequestParam("pageSize") int pageSize
//        PageHelper.startPage(pageNum, pageSize);
//        startPage();
        // 调用服务层的方法来处理查询

        List<Magicrecord> records = magicrecordService.getMagicrecord(userId);
        // 返回分页信息
        return getDataTable(records);
//        return success(records);
    }

    /**
     * 塔罗牌列表展示
     * @return
     */
    @ApiOperation(value = "塔罗牌列表展示")
    @GetMapping("/getTarotList")
    public TableDataInfo getTarotList(){
        return getDataTable(magicrecordService.getTarotList());
    }
    /**
     * 重写分页对象
     *
     * @param list
     * @return
     */
////    @SuppressWarnings({"rawtypes", "unchecked"})
//    protected PageInfo getDataTable(List<?> list) {
////        TableDataInfo rspData = new TableDataInfo();
////        rspData.setCode(HttpStatus.SUCCESS);
////        rspData.setMsg("查询成功");
////        rspData.setRows(list);
////        rspData.setTotal(new PageInfo(list).getTotal());
//
//        return new PageInfo(list);
//    }
}
