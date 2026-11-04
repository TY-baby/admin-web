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
import com.feitu.individuation.domain.IndividuationBrowseLog;
import com.feitu.individuation.service.IIndividuationBrowseLogService;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

/**
 * 浏览痕迹记录Controller
 * 
 * @author feitu
 * @date 2024-01-08
 */
@RestController
@RequestMapping("/individuation/browse")
public class IndividuationBrowseLogController extends BaseController
{
    @Autowired
    private IIndividuationBrowseLogService individuationBrowseLogService;

    /**
     * 查询浏览痕迹记录列表
     */
    @PreAuthorize("@ss.hasPermi('individuation:browse:list')")
    @GetMapping("/list")
    public TableDataInfo list(IndividuationBrowseLog individuationBrowseLog)
    {
        startPage();
        List<IndividuationBrowseLog> list = individuationBrowseLogService.selectIndividuationBrowseLogList(individuationBrowseLog);
        return getDataTable(list);
    }

    /**
     * 导出浏览痕迹记录列表
     */
    @PreAuthorize("@ss.hasPermi('individuation:browse:export')")
    @Log(title = "浏览痕迹记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, IndividuationBrowseLog individuationBrowseLog)
    {
        List<IndividuationBrowseLog> list = individuationBrowseLogService.selectIndividuationBrowseLogList(individuationBrowseLog);
        ExcelUtil<IndividuationBrowseLog> util = new ExcelUtil<IndividuationBrowseLog>(IndividuationBrowseLog.class);
        util.exportExcel(response, list, "浏览痕迹记录数据");
    }

    /**
     * 获取浏览痕迹记录详细信息
     */
    @PreAuthorize("@ss.hasPermi('individuation:browse:query')")
    @GetMapping(value = "/{browseId}")
    public AjaxResult getInfo(@PathVariable("browseId") Long browseId)
    {
        return success(individuationBrowseLogService.selectIndividuationBrowseLogByBrowseId(browseId));
    }

    /**
     * 新增浏览痕迹记录
     */
    @PreAuthorize("@ss.hasPermi('individuation:browse:add')")
    @Log(title = "浏览痕迹记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody IndividuationBrowseLog individuationBrowseLog)
    {
        return toAjax(individuationBrowseLogService.insertIndividuationBrowseLog(individuationBrowseLog));
    }

    /**
     * 修改浏览痕迹记录
     */
    @PreAuthorize("@ss.hasPermi('individuation:browse:edit')")
    @Log(title = "浏览痕迹记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody IndividuationBrowseLog individuationBrowseLog)
    {
        return toAjax(individuationBrowseLogService.updateIndividuationBrowseLog(individuationBrowseLog));
    }

    /**
     * 删除浏览痕迹记录
     */
    @PreAuthorize("@ss.hasPermi('individuation:browse:remove')")
    @Log(title = "浏览痕迹记录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{browseIds}")
    public AjaxResult remove(@PathVariable Long[] browseIds)
    {
        return toAjax(individuationBrowseLogService.deleteIndividuationBrowseLogByBrowseIds(browseIds));
    }
}
