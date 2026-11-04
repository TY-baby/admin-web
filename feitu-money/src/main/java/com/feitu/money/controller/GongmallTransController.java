package com.feitu.money.controller;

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
import com.feitu.money.domain.GongmallTrans;
import com.feitu.money.service.IGongmallTransService;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

/**
 * 工猫提现Controller
 * 
 * @author feitu
 * @date 2023-12-28
 */
@RestController
@RequestMapping("/money/trans")
public class GongmallTransController extends BaseController
{
    @Autowired
    private IGongmallTransService gongmallTransService;

    /**
     * 查询工猫提现列表
     */
    @PreAuthorize("@ss.hasPermi('money:trans:list')")
    @GetMapping("/list")
    public TableDataInfo list(GongmallTrans gongmallTrans)
    {
        startPage();
        List<GongmallTrans> list = gongmallTransService.selectGongmallTransList(gongmallTrans);
        return getDataTable(list);
    }

    /**
     * 导出工猫提现列表
     */
    @PreAuthorize("@ss.hasPermi('money:trans:export')")
    @Log(title = "工猫提现", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, GongmallTrans gongmallTrans)
    {
        List<GongmallTrans> list = gongmallTransService.selectGongmallTransList(gongmallTrans);
        ExcelUtil<GongmallTrans> util = new ExcelUtil<GongmallTrans>(GongmallTrans.class);
        util.exportExcel(response, list, "工猫提现数据");
    }

    /**
     * 获取工猫提现详细信息
     */
    @PreAuthorize("@ss.hasPermi('money:trans:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(gongmallTransService.selectGongmallTransById(id));
    }

    /**
     * 新增工猫提现
     */
    @PreAuthorize("@ss.hasPermi('money:trans:add')")
    @Log(title = "工猫提现", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody GongmallTrans gongmallTrans)
    {
        return toAjax(gongmallTransService.insertGongmallTrans(gongmallTrans));
    }

    /**
     * 修改工猫提现
     */
    @PreAuthorize("@ss.hasPermi('money:trans:edit')")
    @Log(title = "工猫提现", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody GongmallTrans gongmallTrans)
    {
        return toAjax(gongmallTransService.updateGongmallTrans(gongmallTrans));
    }

    /**
     * 删除工猫提现
     */
    @PreAuthorize("@ss.hasPermi('money:trans:remove')")
    @Log(title = "工猫提现", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(gongmallTransService.deleteGongmallTransByIds(ids));
    }
}
