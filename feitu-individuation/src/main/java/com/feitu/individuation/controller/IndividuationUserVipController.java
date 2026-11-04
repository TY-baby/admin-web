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
import com.feitu.individuation.domain.IndividuationUserVip;
import com.feitu.individuation.service.IIndividuationUserVipService;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

/**
 * vip购买记录Controller
 * 
 * @author feitu
 * @date 2024-01-09
 */
@RestController
@RequestMapping("/individuation/uservip")
public class IndividuationUserVipController extends BaseController
{
    @Autowired
    private IIndividuationUserVipService individuationUserVipService;

    /**
     * 查询vip购买记录列表
     */
    @PreAuthorize("@ss.hasPermi('individuation:uservip:list')")
    @GetMapping("/list")
    public TableDataInfo list(IndividuationUserVip individuationUserVip)
    {
        startPage();
        List<IndividuationUserVip> list = individuationUserVipService.selectIndividuationUserVipList(individuationUserVip);
        return getDataTable(list);
    }

    /**
     * 导出vip购买记录列表
     */
    @PreAuthorize("@ss.hasPermi('individuation:uservip:export')")
    @Log(title = "vip购买记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, IndividuationUserVip individuationUserVip)
    {
        List<IndividuationUserVip> list = individuationUserVipService.selectIndividuationUserVipList(individuationUserVip);
        ExcelUtil<IndividuationUserVip> util = new ExcelUtil<IndividuationUserVip>(IndividuationUserVip.class);
        util.exportExcel(response, list, "vip购买记录数据");
    }

    /**
     * 获取vip购买记录详细信息
     */
    @PreAuthorize("@ss.hasPermi('individuation:uservip:query')")
    @GetMapping(value = "/{userVipId}")
    public AjaxResult getInfo(@PathVariable("userVipId") Long userVipId)
    {
        return success(individuationUserVipService.selectIndividuationUserVipByUserVipId(userVipId));
    }

    /**
     * 新增vip购买记录
     */
    @PreAuthorize("@ss.hasPermi('individuation:uservip:add')")
    @Log(title = "vip购买记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody IndividuationUserVip individuationUserVip)
    {
        return toAjax(individuationUserVipService.insertIndividuationUserVip(individuationUserVip));
    }

    /**
     * 修改vip购买记录
     */
    @PreAuthorize("@ss.hasPermi('individuation:uservip:edit')")
    @Log(title = "vip购买记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody IndividuationUserVip individuationUserVip)
    {
        return toAjax(individuationUserVipService.updateIndividuationUserVip(individuationUserVip));
    }

    /**
     * 删除vip购买记录
     */
    @PreAuthorize("@ss.hasPermi('individuation:uservip:remove')")
    @Log(title = "vip购买记录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{userVipIds}")
    public AjaxResult remove(@PathVariable Long[] userVipIds)
    {
        return toAjax(individuationUserVipService.deleteIndividuationUserVipByUserVipIds(userVipIds));
    }
}
