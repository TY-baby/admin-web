package com.feitu.app.controller;

import cn.hutool.core.util.ObjectUtil;
import com.feitu.app.domain.BroadcastGuildExit;
import com.feitu.app.service.IBroadcastGuildExitService;
import com.feitu.app.service.server.FeituAppBroadcastGuildServer;
import com.feitu.app.utils.broadcastguild.AppBroadcastGuildUtils;
import com.feitu.broadcast.domain.BroadcastGuild;
import com.feitu.common.annotation.Log;
import com.feitu.common.annotation.RepeatSubmit;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.enums.BusinessType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * \* @author: Predator
 * \* Date: 2024/1/9 13:43
 * \* Description:
 * \ app端工会创建注册
 */
@RestController
@RequestMapping("/feitu/app/broadcast")
public class FeiTuAppBroadcastGuildController extends BaseController {

    @Autowired
    private FeituAppBroadcastGuildServer feituAppBroadcastGuildServer;

    @Autowired
    private IBroadcastGuildExitService broadcastGuildExitService;

    /***
     *	\* @return java.lang.String
     *  \* @Date 2023/11/20 20:10
     *  \* @Author Predator
     *  \* @Description  检验是否有创建一半的工会
     **/
    @Log(title = "App创建公会", businessType = BusinessType.INSERT)
    @GetMapping("/selectBroadcastGuild")
    public AjaxResult selectBroadcastGuild() {
        //查询是否存在用户工会
        BroadcastGuild broadcastGuild = feituAppBroadcastGuildServer.selectBroadcastGuild();

        return ObjectUtil.isNotEmpty(broadcastGuild) ?
                success(broadcastGuild).put("step", AppBroadcastGuildUtils.resultStep(broadcastGuild)) :
                error();
    }

    /***
     *	\* @param broadcastGuild 信息
     *  \* @Date 2023/11/20 20:10
     *  \* @Author Predator
     *  \* @Description  设置 对公 对私判断
     *  \*
     **/
    @Log(title = "设置 对公   对私判断", businessType = BusinessType.INSERT)
    @PostMapping("/setGuildMode")
    public AjaxResult setGuildMode(String guildMode) {
        return feituAppBroadcastGuildServer.setGuildMode(guildMode) ? success() : error();
    }

    /**
     * App注册修改公会
     *
     * @param broadcastGuild App修改工会数据
     */
    @Log(title = "修改公会", businessType = BusinessType.UPDATE)
    @PutMapping("/update")
    @RepeatSubmit(interval = 500)
    public AjaxResult update(@RequestBody BroadcastGuild broadcastGuild) {
        return toAjax(feituAppBroadcastGuildServer.updateBroadcastGuild(broadcastGuild));
    }



    /***
     *	\* @param broadcastGuild 信息
     *  \* @Date 2023/11/20 20:10
     *  \* @Author Predator
     *  \* @Description  提交审核工会
     *  \*
     **/
    @Log(title = "提交审核工会", businessType = BusinessType.UPDATE)
    @PutMapping("/submit")
    public AjaxResult submit(@RequestBody BroadcastGuild broadcastGuild) {
        return toAjax(feituAppBroadcastGuildServer.submit(broadcastGuild));
    }

    /**
     * @return com.feitu.common.core.domain.AjaxResult
     * @Date 2024/2/6 11:44
     * @Author Predator
     * @Description 查询用户退出工会信息
     **/
    @Log(title = "查询结果", businessType = BusinessType.UPDATE)
    @GetMapping("/selectExitGuild")
    @RepeatSubmit(interval = 500)
    public AjaxResult selectExitGuild() {
        BroadcastGuildExit broadcastGuildExit = broadcastGuildExitService.selectExitGuild();
        return ObjectUtil.isNotEmpty(broadcastGuildExit) ? success(broadcastGuildExit) : error("没有申请信息");
    }

    /**
     * @param userReason 退出公会原因参数
     * @return com.feitu.common.core.domain.AjaxResult
     * @Date 2024/1/16 13:25
     * @Author Predator
     * @Description 退出工会
     **/
    @Log(title = "退出工会", businessType = BusinessType.UPDATE)
    @GetMapping("/exitGuild")
    @RepeatSubmit(interval = 500)
    public AjaxResult exitGuild(String userReason) {
        return toAjax(broadcastGuildExitService.exitGuild(userReason));
    }

    /**
     * @return com.feitu.common.core.domain.AjaxResult
     * @Date 2024/2/3 15:00
     * @Author Predator
     * @Description 强制退出工会
     **/
    @Log(title = "强制退出工会", businessType = BusinessType.UPDATE)
    @PostMapping("/forceExit")
    @RepeatSubmit(interval = 500)
    public AjaxResult forceExit() {
        return broadcastGuildExitService.forceExit() ? success("退出成功！") : error("退出失败！");
    }


    /**
     * @param guildId 工会id
     * @return com.feitu.common.core.domain.AjaxResult
     * @Date 2024/3/1 13:25
     * @Author Predator
     * @Description 根据工会id查询退出申请信息
     **/
    @GetMapping("/exitList")
    public AjaxResult selectGuildList(Long guildId){
        return success(broadcastGuildExitService.selectList(guildId));
    }

    /**
     * @param id id
     * @param status 1通过  2拒绝
     * @return com.feitu.common.core.domain.AjaxResult
     * @Date 2024/3/1 13:41
     * @Author Predator
     * @Description app用户审核退出工会操作
     **/
    @GetMapping("/examine")
    public AjaxResult examineExit(String id,String status){
        return toAjax(broadcastGuildExitService.examineExit(id,status));
    }
}
