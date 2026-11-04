package com.feitu.gift.controller;

import com.alibaba.fastjson.JSON;
import com.feitu.common.annotation.DataScope;
import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.common.domain.MessageInfo;
import com.feitu.common.enums.BusinessType;
import com.feitu.common.exception.MiaoYuAssert;
import com.feitu.common.exception.ResponseCode;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.common.utils.SnowFlakeUtil;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.utils.zego.message.MessageBody;
import com.feitu.common.utils.zego.message.RequestParamVO;
import com.feitu.gift.domain.GiftGift;
import com.feitu.common.domain.GiftDTO;
import com.feitu.gift.domain.dto.GiveGift;
import com.feitu.common.domain.GiftGiftForm;
import com.feitu.gift.rabbitmq.GiftCustomSender;
import com.feitu.gift.service.IGiftGiftService;
import com.feitu.money.service.OrderService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 礼物Controller
 *
 * @author feitu
 * @date 2023-11-11
 */
@RestController
@RequestMapping("/gift/gift")
@Api(tags = "礼物模块")
public class GiftGiftController extends BaseController {
    @Autowired
    private IGiftGiftService giftGiftService;
    @Autowired
    private GiftCustomSender customSender;
    @Autowired
    private OrderService orderService;

    /**
     * 查询礼物列表
     */
    @PreAuthorize("@ss.hasPermi('gift:gift:list')")
    @GetMapping("/list")
    public TableDataInfo list(GiftGift giftGift) {
        startPage();
        List<GiftGift> list = giftGiftService.selectGiftGiftList(giftGift);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('gift:gift:list')")
    @GetMapping("/getList")
    public TableDataInfo getList(GiftGift giftGift) {
        List<GiftGift> list = giftGiftService.selectGiftGiftList(giftGift);
        return getDataTable(list);
    }

    /**
     * 导出礼物列表
     */
    @PreAuthorize("@ss.hasPermi('gift:gift:export')")
    @Log(title = "礼物", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, GiftGift giftGift) {
        List<GiftGift> list = giftGiftService.selectGiftGiftList(giftGift);
        ExcelUtil<GiftGift> util = new ExcelUtil<GiftGift>(GiftGift.class);
        util.exportExcel(response, list, "礼物数据");
    }

    /**
     * 获取礼物详细信息
     */
    @PreAuthorize("@ss.hasPermi('gift:gift:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(giftGiftService.selectGiftGiftById(id));
    }

    /**
     * 新增礼物
     */
    @PreAuthorize("@ss.hasPermi('gift:gift:add')")
    @Log(title = "礼物", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody GiftGift giftGift) {
        return toAjax(giftGiftService.insertGiftGift(giftGift));
    }
    @PreAuthorize("@ss.hasPermi('gift:gift:addBoxGift')")
    @Log(title = "礼物", businessType = BusinessType.INSERT)
    @PostMapping("/addBoxGift")
    public AjaxResult addBoxGift(@RequestBody GiftGift giftGift) {
        return toAjax(giftGiftService.insertGiftBox(giftGift));
    }

    /**
     * 修改礼物
     */
    @PreAuthorize("@ss.hasPermi('gift:gift:edit')")
    @Log(title = "礼物", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody GiftGift giftGift) {
        return toAjax(giftGiftService.updateGiftGift(giftGift));
    }

    /**
     * 删除礼物
     */
    @PreAuthorize("@ss.hasPermi('gift:gift:remove')")
    @Log(title = "礼物", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}/{delFlag}")
    public AjaxResult remove(@PathVariable Long[] ids,@PathVariable Long delFlag) {
        return toAjax(giftGiftService.deleteGiftGiftByIds(delFlag,ids));
    }

    /**
     * 赠送礼物(app)
     *
     * @return
     */
    @PostMapping("/addGiftToAchor")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "anchorIds", value = "主播id", required = true, dataType = "Long", dataTypeClass = List.class),
            @ApiImplicitParam(name = "giftId", value = "礼物id", required = true, dataType = "Long", dataTypeClass = Long.class),
            @ApiImplicitParam(name = "giftKindId", value = "礼物类型", required = true, dataType = "Long", dataTypeClass = Long.class),
            @ApiImplicitParam(name = "roomId", value = "房间id", required = true, dataType = "Long", dataTypeClass = Long.class),
            @ApiImplicitParam(name = "number", value = "礼物数量", required = true, dataType = "Long", dataTypeClass = Long.class),
            @ApiImplicitParam(name = "userId", value = "用户id", dataType = "Long", dataTypeClass = Long.class),
            @ApiImplicitParam(name = "payMethod", value = "支付方式", dataType = "Long", dataTypeClass = Long.class),
            @ApiImplicitParam(name = "debutLogId", value = "开播id", dataType = "Long", dataTypeClass = Long.class),
    })
    public AjaxResult addGiftToAchor(@Validated(value = GiftDTO.MyValidationGroupSequence.class) @RequestBody GiftDTO giftDTO) {
        Integer realAuthenticationStatus = SecurityUtils.getLoginUser().getSysUserApp().getSysUserInformation().getRealAuthenticationStatus();
        List<GiftGiftForm> list=null;
        if(realAuthenticationStatus==0 || realAuthenticationStatus == 1 ){
            list = giftGiftService.addGiftToAchor(giftDTO);
        }else{
            MiaoYuAssert.isBoolean(true, ResponseCode.RESPONSE_CODE_404);
        }
        return AjaxResult.success(list);
    }

    @PostMapping("/giveUserGift")
    public AjaxResult giveUserGift(@RequestBody GiveGift giveGift){
        return toAjax(giftGiftService.giveUserGift(giveGift));
    }


    @GetMapping("/getGiftList")
    public AjaxResult getGiftList() {
        return success(giftGiftService.getGiftList());
    }

    /**
     * 支出
     *
     * @return
     */
    @GetMapping("/getExpenditure")
    public TableDataInfo getExpenditure() {
        startPage();
        return getDataTable(giftGiftService.getExpenditure());
    }

    /**
     * 收入
     *
     * @return
     */
    @GetMapping("/getIncome")
    public TableDataInfo getIncome() {
        startPage();
        return getDataTable(giftGiftService.getIncome());
    }

    /**
     * 贡献
     *
     * @param deButLogId
     * @return
     */
    @GetMapping("/getContributionList")
    public TableDataInfo getContributionList(@RequestParam(value = "deButLogId", required = true) Long deButLogId) {
        startPage();
        return getDataTable(giftGiftService.getContributionList(deButLogId));
    }

    /**
     * 魅力
     * @param deButLogId
     * @return
     */
    @GetMapping("/getCharmList")
    public TableDataInfo getCharmList(@RequestParam(value = "deButLogId", required = true) Long deButLogId) {
        startPage();
        return getDataTable(giftGiftService.getCharmList(deButLogId));
    }
    /**
     * 获取用户收入记录
     *
     * @return
     */
    @GetMapping("/statistics")
    public AjaxResult statistics(Long deButLogId) {
        return AjaxResult.success(giftGiftService.statistics(deButLogId));
    }

    @GetMapping("/giftWall")
    @ApiImplicitParam(name = "userId", value = "用户id", required = true, dataType = "Long", dataTypeClass = Long.class)
    public AjaxResult giftWall(@RequestParam Long userId) {
        clearPage();
        return AjaxResult.success(giftGiftService.giftWall(userId));
    }

    @PostMapping("/cleanUpCharm")
    public AjaxResult cleanUpCharm(@RequestBody GiftDTO giftDTO){
        int i = giftGiftService.cleanUpCharm(giftDTO);
        return success();
    }

    @PostMapping("/broadcast")
    public AjaxResult postBroadcast(@RequestBody String text){
        System.out.println(text);
        Long userId = SecurityUtils.getUserId();
        Date now = new Date();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String format = simpleDateFormat.format(now);
        int i = orderService.minusDiamond(userId, new BigDecimal(30), "5", SnowFlakeUtil.getSnowFlakeId().toString(), "全服通告", format, 0L);
        MiaoYuAssert.insufficient(i, ResponseCode.RESPONSE_CODE_40033);
//        giftGiftService.postBroadcast(userId,now,text);
        MessageInfo messageInfo = new MessageInfo();
        messageInfo.setUserName(SecurityUtils.getLoginUser().getSysUserApp().getSysUserInformation().getNickName());
        MessageBody messageBody = new MessageBody();
        messageInfo.setType(4);
        messageInfo.setContext(text);
        messageBody.setMessage(JSON.toJSONString(messageInfo));
        RequestParamVO requestParamVO = new RequestParamVO();
        // 发送广播消息
        requestParamVO.setFromUserId(userId.toString());
        requestParamVO.setMessageType(1L);
        requestParamVO.setMessageBody(messageBody);
        Map<String, Object> messageMap = new HashMap<>();
        messageMap.put("FromUserId", requestParamVO.getFromUserId());
        messageMap.put("MessageType", requestParamVO.getMessageType());
        messageMap.put("MessageBody", requestParamVO.getMessageBody());
        customSender.sendZEGOMessage(messageMap);
        return success();
    }
}
