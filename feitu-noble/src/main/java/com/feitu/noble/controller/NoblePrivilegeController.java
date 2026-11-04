package com.feitu.noble.controller;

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
import com.feitu.noble.domain.NoblePrivilege;
import com.feitu.noble.service.INoblePrivilegeService;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

/**
 * 贵族特权Controller
 * 
 * @author feitu
 * @date 2023-11-03
 */
@RestController
@RequestMapping("/noble/privilege")
public class NoblePrivilegeController extends BaseController
{
    @Autowired
    private INoblePrivilegeService noblePrivilegeService;

    /**
     * 查询贵族特权列表
     */
    @PreAuthorize("@ss.hasPermi('noble:privilege:list')")
    @GetMapping("/list")
    public TableDataInfo list(NoblePrivilege noblePrivilege)
    {
        startPage();
        List<NoblePrivilege> list = noblePrivilegeService.selectNoblePrivilegeList(noblePrivilege);
        return getDataTable(list);
    }

    /**
     * 导出贵族特权列表
     */
    @PreAuthorize("@ss.hasPermi('noble:privilege:export')")
    @Log(title = "贵族特权", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, NoblePrivilege noblePrivilege)
    {
        List<NoblePrivilege> list = noblePrivilegeService.selectNoblePrivilegeList(noblePrivilege);
        ExcelUtil<NoblePrivilege> util = new ExcelUtil<NoblePrivilege>(NoblePrivilege.class);
        util.exportExcel(response, list, "贵族特权数据");
    }

    /**
     * 获取贵族特权详细信息
     */
    @PreAuthorize("@ss.hasPermi('noble:privilege:query')")
    @GetMapping(value = "/{privilegeId}")
    public AjaxResult getInfo(@PathVariable("privilegeId") Long privilegeId)
    {
        return success(noblePrivilegeService.selectNoblePrivilegeByPrivilegeId(privilegeId));
    }

    /**
     * 新增贵族特权
     */
    @PreAuthorize("@ss.hasPermi('noble:privilege:add')")
    @Log(title = "贵族特权", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody NoblePrivilege noblePrivilege)
    {
        return toAjax(noblePrivilegeService.insertNoblePrivilege(noblePrivilege));
    }

    /**
     * 修改贵族特权
     */
    @PreAuthorize("@ss.hasPermi('noble:privilege:edit')")
    @Log(title = "贵族特权", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody NoblePrivilege noblePrivilege)
    {
        return toAjax(noblePrivilegeService.updateNoblePrivilege(noblePrivilege));
    }

    /**
     * 删除贵族特权
     */
    @PreAuthorize("@ss.hasPermi('noble:privilege:remove')")
    @Log(title = "贵族特权", businessType = BusinessType.DELETE)
	@DeleteMapping("/{privilegeIds}")
    public AjaxResult remove(@PathVariable Long[] privilegeIds)
    {
        return toAjax(noblePrivilegeService.deleteNoblePrivilegeByPrivilegeIds(privilegeIds));
    }
}
