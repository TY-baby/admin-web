package com.feitu.individuation.controller;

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
import com.feitu.individuation.domain.IndividuationVip;
import com.feitu.individuation.service.IIndividuationVipService;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

/**
 * vip管理Controller
 * 
 * @author feitu
 * @date 2024-01-09
 */
@RestController
@RequestMapping("/individuation/vip")
public class IndividuationVipController extends BaseController
{
    @Autowired
    private IIndividuationVipService individuationVipService;

    /**
     * 查询vip管理列表
     */
    @PreAuthorize("@ss.hasPermi('individuation:vip:list')")
    @GetMapping("/list")
    public TableDataInfo list(IndividuationVip individuationVip)
    {
        startPage();
        List<IndividuationVip> list = individuationVipService.selectIndividuationVipList(individuationVip);
        return getDataTable(list);
    }

    /**
     * 导出vip管理列表
     */
    @PreAuthorize("@ss.hasPermi('individuation:vip:export')")
    @Log(title = "vip管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, IndividuationVip individuationVip)
    {
        List<IndividuationVip> list = individuationVipService.selectIndividuationVipList(individuationVip);
        ExcelUtil<IndividuationVip> util = new ExcelUtil<IndividuationVip>(IndividuationVip.class);
        util.exportExcel(response, list, "vip管理数据");
    }

    /**
     * 获取vip管理详细信息
     */
    @PreAuthorize("@ss.hasPermi('individuation:vip:query')")
    @GetMapping(value = "/{vipId}")
    public AjaxResult getInfo(@PathVariable("vipId") Long vipId)
    {
        return success(individuationVipService.selectIndividuationVipByVipId(vipId));
    }

    /**
     * 新增vip管理
     */
    @PreAuthorize("@ss.hasPermi('individuation:vip:add')")
    @Log(title = "vip管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody IndividuationVip individuationVip)
    {
        return toAjax(individuationVipService.insertIndividuationVip(individuationVip));
    }

    /**
     * 修改vip管理
     */
    @PreAuthorize("@ss.hasPermi('individuation:vip:edit')")
    @Log(title = "vip管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody IndividuationVip individuationVip)
    {
        return toAjax(individuationVipService.updateIndividuationVip(individuationVip));
    }

    /**
     * 删除vip管理
     */
    @PreAuthorize("@ss.hasPermi('individuation:vip:remove')")
    @Log(title = "vip管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{vipIds}")
    public AjaxResult remove(@PathVariable Long[] vipIds)
    {
        return toAjax(individuationVipService.deleteIndividuationVipByVipIds(vipIds));
    }
}
