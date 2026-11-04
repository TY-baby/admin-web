package com.feitu.broadcast.controller;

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
import com.feitu.broadcast.domain.BroadcastAuthority;
import com.feitu.broadcast.service.IBroadcastAuthorityService;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

/**
 * 公会权限Controller
 * 
 * @author LJ
 * @date 2023-10-14
 */
@RestController
@RequestMapping("/broadcast/authority")
public class BroadcastAuthorityController extends BaseController
{
    @Autowired
    private IBroadcastAuthorityService broadcastAuthorityService;

    /**
     * 查询公会权限列表
     */
    @PreAuthorize("@ss.hasPermi('broadcast:authority:list')")
    @GetMapping("/list")
    public TableDataInfo list(BroadcastAuthority broadcastAuthority)
    {
        startPage();
        List<BroadcastAuthority> list = broadcastAuthorityService.selectBroadcastAuthorityList(broadcastAuthority);
        return getDataTable(list);
    }

    /**
     * 导出公会权限列表
     */
    @PreAuthorize("@ss.hasPermi('broadcast:authority:export')")
    @Log(title = "公会权限", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BroadcastAuthority broadcastAuthority)
    {
        List<BroadcastAuthority> list = broadcastAuthorityService.selectBroadcastAuthorityList(broadcastAuthority);
        ExcelUtil<BroadcastAuthority> util = new ExcelUtil<BroadcastAuthority>(BroadcastAuthority.class);
        util.exportExcel(response, list, "公会权限数据");
    }

    /**
     * 获取公会权限详细信息
     */
    @PreAuthorize("@ss.hasPermi('broadcast:authority:query')")
    @GetMapping(value = "/{authorityId}")
    public AjaxResult getInfo(@PathVariable("authorityId") Long authorityId)
    {
        return success(broadcastAuthorityService.selectBroadcastAuthorityByAuthorityId(authorityId));
    }

    /**
     * 新增公会权限
     */
    @PreAuthorize("@ss.hasPermi('broadcast:authority:add')")
    @Log(title = "公会权限", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BroadcastAuthority broadcastAuthority)
    {
        return toAjax(broadcastAuthorityService.insertBroadcastAuthority(broadcastAuthority));
    }

    /**
     * 修改公会权限
     */
    @PreAuthorize("@ss.hasPermi('broadcast:authority:edit')")
    @Log(title = "公会权限", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BroadcastAuthority broadcastAuthority)
    {
        return toAjax(broadcastAuthorityService.updateBroadcastAuthority(broadcastAuthority));
    }

    /**
     * 删除公会权限
     */
    @PreAuthorize("@ss.hasPermi('broadcast:authority:remove')")
    @Log(title = "公会权限", businessType = BusinessType.DELETE)
	@DeleteMapping("/{authorityIds}")
    public AjaxResult remove(@PathVariable Long[] authorityIds)
    {
        return toAjax(broadcastAuthorityService.deleteBroadcastAuthorityByAuthorityIds(authorityIds));
    }

}
