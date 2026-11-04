package com.feitu.broadcast.controller;

import com.feitu.common.constant.NumberConstant;
import com.feitu.broadcast.domain.BroadcastSpecial;
import com.feitu.broadcast.service.IBroadcastRoomService;
import com.feitu.broadcast.service.IBroadcastSpecialService;
import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.common.enums.BusinessType;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.common.utils.poi.ExcelUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 靓号管理Controller
 *
 * @author LJ
 * @date 2023-10-19
 */
@RestController
@RequestMapping("/broadcast/special")
public class BroadcastSpecialController extends BaseController
{
    @Autowired
    private IBroadcastSpecialService broadcastSpecialService;
    @Autowired
    private IBroadcastRoomService iBroadcastRoomService;

    /**
     * 查询靓号管理列表
     */
    @PreAuthorize("@ss.hasPermi('broadcast:special:list')")
    @GetMapping("/list")
    public TableDataInfo list(BroadcastSpecial broadcastSpecial)
    {
        startPage();
        List<BroadcastSpecial> list = broadcastSpecialService.selectBroadcastSpecialList(broadcastSpecial);
        return getDataTable(list);
    }

    /**
     * 导出靓号管理列表
     */
    @PreAuthorize("@ss.hasPermi('broadcast:special:export')")
    @Log(title = "靓号管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BroadcastSpecial broadcastSpecial)
    {
        List<BroadcastSpecial> list = broadcastSpecialService.selectBroadcastSpecialList(broadcastSpecial);
        ExcelUtil<BroadcastSpecial> util = new ExcelUtil<BroadcastSpecial>(BroadcastSpecial.class);
        util.exportExcel(response, list, "靓号管理数据");
    }

    /**
     * 获取靓号管理详细信息
     */
    @PreAuthorize("@ss.hasPermi('broadcast:special:query')")
    @GetMapping(value = "/{specialId}")
    public AjaxResult getInfo(@PathVariable("specialId") Long specialId)
    {
        return success(broadcastSpecialService.selectBroadcastSpecialBySpecialId(specialId));
    }

    /**
     * 新增靓号管理
     */
    @PreAuthorize("@ss.hasPermi('broadcast:special:add')")
    @Log(title = "靓号管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody BroadcastSpecial broadcastSpecial)
    {
        return toAjax(broadcastSpecialService.insertBroadcastSpecial(broadcastSpecial));
    }

    /**
     * 修改靓号管理
     */
    @PreAuthorize("@ss.hasPermi('broadcast:special:edit')")
    @Log(title = "靓号管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody BroadcastSpecial broadcastSpecial)
    {
        return toAjax(broadcastSpecialService.updateBroadcastSpecial(broadcastSpecial));
    }
    /**
     * 赠送
     */
    @PreAuthorize("@ss.hasPermi('broadcast:special:give')")
    @Log(title = "赠送", businessType = BusinessType.UPDATE)
    @PutMapping("/giveSpecial")
    public AjaxResult giveSpecial(@RequestBody BroadcastSpecial broadcastSpecial)
    {
        BroadcastSpecial bs = broadcastSpecialService.selectBroadcastSpecialBySpecialId(broadcastSpecial.getSpecialId());
        iBroadcastRoomService.saveRoomOne(broadcastSpecial.getRoomId(),bs);
        broadcastSpecial.setObtainType(NumberConstant.ONE_STRING);
        broadcastSpecial.setGiveBy(SecurityUtils.getUserId());
        return toAjax(broadcastSpecialService.giveSpecial(broadcastSpecial));
    }
    /**
     * 购买
     */
    @Log(title = "购买", businessType = BusinessType.UPDATE)
    @PutMapping("/buySpecial")
    public AjaxResult buySpecial(@Validated @RequestBody BroadcastSpecial broadcastSpecial)
    {
        broadcastSpecial.setObtainType(NumberConstant.ZERO_STRING);
        return toAjax(broadcastSpecialService.giveSpecial(broadcastSpecial));
    }
    /**
     * 删除靓号管理
     */
    @PreAuthorize("@ss.hasPermi('broadcast:special:remove')")
    @Log(title = "靓号管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{specialIds}")
    public AjaxResult remove(@PathVariable List<Long> specialIds)
    {
        return toAjax(broadcastSpecialService.deleteBroadcastSpecialBySpecialIds(specialIds));
    }
}
