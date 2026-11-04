package com.feitu.law.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
import com.feitu.law.constant.NumberConstant;
import com.feitu.law.domain.LawRoomSpecial;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.enums.BusinessType;
import com.feitu.law.domain.LawSpecial;
import com.feitu.law.service.ILawSpecialService;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

import static com.feitu.law.constant.BaseConstans.*;

/**
 * 靓号管理Controller
 *
 * @author LJ
 * @date 2023-12-04
 */
@RestController
@RequestMapping("/law/special")
public class LawSpecialController extends BaseController
{
    @Autowired
    private ILawSpecialService broadcastSpecialService;

    /**
     * 查询靓号管理列表
     */
    @PreAuthorize("@ss.hasPermi('law:special:list')")
    @GetMapping("/list")
    public TableDataInfo list(LawSpecial lawSpecial)
    {
        startPage();
        List<LawSpecial> list = broadcastSpecialService.selectBroadcastSpecialList(lawSpecial);
        return getDataTable(list);
    }

    /**
     * 导出靓号管理列表
     */
    @PreAuthorize("@ss.hasPermi('law:special:export')")
    @Log(title = "靓号管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, LawSpecial lawSpecial)
    {
        List<LawSpecial> list = broadcastSpecialService.selectBroadcastSpecialList(lawSpecial);
        ExcelUtil<LawSpecial> util = new ExcelUtil<>(LawSpecial.class);
        util.exportExcel(response, list, "靓号管理数据");
    }

    /**
     * 获取靓号管理详细信息
     */
    @PreAuthorize("@ss.hasPermi('law:special:query')")
    @GetMapping(value = "/{specialId}")
    public AjaxResult getInfo(@PathVariable("specialId") Long specialId)
    {
        return success(broadcastSpecialService.selectBroadcastSpecialBySpecialId(specialId));
    }

    /**
     * 新增靓号管理
     */
    @PreAuthorize("@ss.hasPermi('law:special:add')")
    @Log(title = "靓号管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody LawSpecial lawSpecial)
    {
        return toAjax(broadcastSpecialService.insertBroadcastSpecial(lawSpecial));
    }

    /**
     * 修改靓号管理
     */
    @PreAuthorize("@ss.hasPermi('law:special:edit')")
    @Log(title = "靓号管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody LawSpecial lawSpecial)
    {
        return toAjax(broadcastSpecialService.updateBroadcastSpecial(lawSpecial));
    }
    /**
     * 赠送/购买
     */
    @PreAuthorize("@ss.hasPermi('law:special:give')")
    @Log(title = "赠送", businessType = BusinessType.INSERT)
    @PutMapping("/giveSpecial")
    public AjaxResult giveRoomSpecial(@RequestBody @Validated  LawRoomSpecial lawRoomSpecial)
    {
        lawRoomSpecial.setObtainType(NumberConstant.ZERO_STRING);
        return toAjax(broadcastSpecialService.giveSpecial(lawRoomSpecial));
    }

    /**
     * 删除靓号管理
     */
    @PreAuthorize("@ss.hasPermi('law:special:remove')")
    @Log(title = "靓号管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{specialIds}")
    public AjaxResult remove(@PathVariable List<Long> specialIds)
    {
        return toAjax(broadcastSpecialService.deleteBroadcastSpecialBySpecialIds(specialIds));
    }
    /**
     *随机生成靓号
     */
    @PreAuthorize("@ss.hasPermi('law:special:random')")
    @GetMapping("/randomSpecial/{specialType}/{value}")
    public AjaxResult randomSpecial(@PathVariable String specialType, @PathVariable Integer value){
        return success( broadcastSpecialService.randomSpecial(specialType,value));

    }
    /**
     *获取购买历史记录
     */
    @PreAuthorize("@ss.hasPermi('law:special:random')")
    @GetMapping("/purchaseRecord")
    public TableDataInfo purchaseRecord(LawSpecial lawSpecial) {
        startPage();
        List<LawSpecial> list = broadcastSpecialService.purchaseRecord(lawSpecial);
        return getDataTable(list);
    }



}
