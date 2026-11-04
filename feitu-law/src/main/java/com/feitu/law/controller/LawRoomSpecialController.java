package com.feitu.law.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.enums.BusinessType;
import com.feitu.law.domain.LawRoomSpecial;
import com.feitu.law.service.ILawRoomSpecialService;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

/**
 * 个人，大厅靓号中间Controller
 * 
 * @author LJ
 * @date 2023-12-02
 */
@RestController
@RequestMapping("/law/specialToRoom")
public class LawRoomSpecialController extends BaseController
{
    @Autowired
    private ILawRoomSpecialService broadcastRoomSpecialService;

    /**
     * 查询个人，大厅靓号中间列表
     */
    @PreAuthorize("@ss.hasPermi('law:specialToRoom:list')")
    @GetMapping("/list")
    public TableDataInfo list(LawRoomSpecial lawRoomSpecial)
    {
        startPage();
        List<LawRoomSpecial> list = broadcastRoomSpecialService.selectBroadcastRoomSpecialList(lawRoomSpecial);
        return getDataTable(list);
    }

    /**
     * 导出个人，大厅靓号中间列表
     */
    @PreAuthorize("@ss.hasPermi('law:specialToRoom:export')")
    @Log(title = "个人，大厅靓号中间", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, LawRoomSpecial lawRoomSpecial)
    {
        List<LawRoomSpecial> list = broadcastRoomSpecialService.selectBroadcastRoomSpecialList(lawRoomSpecial);
        ExcelUtil<LawRoomSpecial> util = new ExcelUtil<LawRoomSpecial>(LawRoomSpecial.class);
        util.exportExcel(response, list, "个人，大厅靓号中间数据");
    }

    /**
     * 获取个人，大厅靓号中间详细信息
     */
    @PreAuthorize("@ss.hasPermi('law:specialToRoom:query')")
    @GetMapping(value = "/{specialRoomId}")
    public AjaxResult getInfo(@PathVariable("specialRoomId") Long specialRoomId)
    {
        return success(broadcastRoomSpecialService.selectBroadcastRoomSpecialBySpecialRoomId(specialRoomId));
    }

    /**
     * 新增个人，大厅靓号中间
     */
    @PreAuthorize("@ss.hasPermi('law:specialToRoom:add')")
    @Log(title = "个人，大厅靓号中间", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody LawRoomSpecial lawRoomSpecial)
    {
        return toAjax(broadcastRoomSpecialService.insertBroadcastRoomSpecial(lawRoomSpecial));
    }

    /**
     * 修改个人，大厅靓号中间
     */
    @PreAuthorize("@ss.hasPermi('law:specialToRoom:edit')")
    @Log(title = "个人，大厅靓号中间", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody LawRoomSpecial lawRoomSpecial)
    {
        return toAjax(broadcastRoomSpecialService.updateBroadcastRoomSpecial(lawRoomSpecial));
    }

    /**
     * 删除个人，大厅靓号中间
     */
    @PreAuthorize("@ss.hasPermi('law:specialToRoom:remove')")
    @Log(title = "个人，大厅靓号中间", businessType = BusinessType.DELETE)
	@DeleteMapping("/{specialRoomIds}")
    public AjaxResult remove(@PathVariable Long[] specialRoomIds)
    {
        return toAjax(broadcastRoomSpecialService.deleteBroadcastRoomSpecialBySpecialRoomIds(specialRoomIds));
    }
}
