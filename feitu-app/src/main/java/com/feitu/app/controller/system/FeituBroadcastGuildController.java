package com.feitu.app.controller.system;

import com.feitu.app.service.server.FeituBroadcastGuildServer;
import com.feitu.broadcast.domain.BroadcastGuild;
import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.enums.BusinessType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import static com.feitu.common.constant.NumberConstant.THREE_STRING;

/**
 * \* @author: Predator
 * \* Date: 2023/11/20 20:05
 * \* Description:
 * \ 后台注册使用
 */
@RestController
@RequestMapping("/feitu/broadcast/guild")
public class FeituBroadcastGuildController extends BaseController {

    @Autowired
    private FeituBroadcastGuildServer feituBroadcastGuildServer;

    /**
     * 注册公会
     */
    @Log(title = "注册公会", businessType = BusinessType.INSERT)
    @PostMapping("/register")
    public AjaxResult register(@RequestBody @Validated BroadcastGuild broadcastGuild) {
        broadcastGuild.setGuildType(THREE_STRING);
        return success(feituBroadcastGuildServer.insertBroadcastGuild(broadcastGuild));
    }

    /**
     * 获取公会入驻信息
     */
    @GetMapping(value = "/getRegisterInfo")
    public AjaxResult getRegisterInfo() {
        return success(feituBroadcastGuildServer.getRegisterInfo());
    }

    /**
     * 注册修改公会
     * @param broadcastGuild 修改工会数据
     */
    @Log(title = "修改公会", businessType = BusinessType.UPDATE)
    @PutMapping("/update")
    public AjaxResult update(@RequestBody BroadcastGuild broadcastGuild) {
        return toAjax(feituBroadcastGuildServer.updateBroadcastGuild(broadcastGuild));
    }
}
