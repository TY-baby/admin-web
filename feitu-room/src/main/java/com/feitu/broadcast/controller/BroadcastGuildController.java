package com.feitu.broadcast.controller;

import com.feitu.broadcast.annotation.ChackRoleAnnotation;
import com.feitu.broadcast.domain.BroadcastGuild;
import com.feitu.broadcast.service.IBroadcastGuildService;
import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.common.enums.BusinessType;
import com.feitu.common.utils.poi.ExcelUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

import static com.feitu.common.constant.NumberConstant.THREE_STRING;
import static com.feitu.common.constant.NumberConstant.ZERO_STRING;

/**
 * 公会
 * Controller
 *
 * @author LJ
 * @date 2023-10-12
 */
@RestController
@RequestMapping("/broadcast/guild")
@Slf4j
public class BroadcastGuildController extends BaseController {
    @Autowired
    private IBroadcastGuildService broadcastGuildService;

    /**
     * 查询公会列表
     */
    @PreAuthorize("@ss.hasPermi('broadcast:guild:list')")
    @GetMapping("/list")
    @ChackRoleAnnotation
    public TableDataInfo list(BroadcastGuild broadcastGuild) {
        startPage();
        List<BroadcastGuild> list = broadcastGuildService.selectBroadcastGuildList(broadcastGuild);
        return getDataTable(list);
    }

    /**
     * 导出公会列表
     */
    @PreAuthorize("@ss.hasPermi('broadcast:guild:export')")
    @Log(title = "公会 ", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ChackRoleAnnotation
    public void export(HttpServletResponse response, BroadcastGuild broadcastGuild) {
        List<BroadcastGuild> list = broadcastGuildService.selectBroadcastGuildList(broadcastGuild);
        ExcelUtil<BroadcastGuild> util = new ExcelUtil<BroadcastGuild>(BroadcastGuild.class);
        util.exportExcel(response, list, "公会数据");
    }

    /**
     * 获取公会详细信息
     */
    @PreAuthorize("@ss.hasPermi('broadcast:guild:query')")
    @GetMapping(value = "/{guildId}")
    public AjaxResult getInfo(@PathVariable("guildId") Long guildId) {
        return success(broadcastGuildService.selectBroadcastGuildByGuildId(guildId));
    }

    /**
     * 新增公会（管理员添加）
     */
    @PreAuthorize("@ss.hasPermi('broadcast:guild:add')")
    @Log(title = "添加公会", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody @Validated BroadcastGuild broadcastGuild) {
        broadcastGuild.setGuildType(ZERO_STRING);
        return success(broadcastGuildService.insertBroadcastGuild(broadcastGuild));
    }

    /**
     * 注册公会
     */
    @Log(title = "注册公会", businessType = BusinessType.INSERT)
    @PostMapping("/register")
    public AjaxResult register(@RequestBody @Validated BroadcastGuild broadcastGuild) {
        broadcastGuild.setGuildType(THREE_STRING);
        return success(broadcastGuildService.insertBroadcastGuild(broadcastGuild));
    }
    /**
     * 获取公会入驻信息
     */
    @GetMapping(value = "/getRegisterInfo")
    @ChackRoleAnnotation
    public AjaxResult getRegisterInfo() {
        return success(broadcastGuildService.getRegisterInfo());
    }

    /**
     * 修改公会
     */
    @Log(title = "修改公会", businessType = BusinessType.UPDATE)
    @PutMapping
    @ChackRoleAnnotation
    public AjaxResult edit(@RequestBody BroadcastGuild broadcastGuild) {
        return toAjax(broadcastGuildService.updateBroadcastGuild(broadcastGuild));
    }

    /**
     * 注册修改公会
     * @param broadcastGuild
     * @return
     */
    @Log(title = "修改公会", businessType = BusinessType.UPDATE)
    @PutMapping("/update")
    @ChackRoleAnnotation
    public AjaxResult update(@RequestBody BroadcastGuild broadcastGuild) {
        return toAjax(broadcastGuildService.updateBroadcastGuild(broadcastGuild));
    }

    /**
     * 删除公会
     */
    @PreAuthorize("@ss.hasPermi('broadcast:guild:remove')")
    @Log(title = "删除公会", businessType = BusinessType.DELETE)
    @DeleteMapping("/{guildIds}")
    public AjaxResult remove(@PathVariable List<Long> guildIds) {
        return toAjax(broadcastGuildService.deleteBroadcastGuildByGuildIds(guildIds));
    }
}
