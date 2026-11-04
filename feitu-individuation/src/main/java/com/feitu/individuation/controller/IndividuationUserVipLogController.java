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
import com.feitu.individuation.domain.IndividuationUserVipLog;
import com.feitu.individuation.service.IIndividuationUserVipLogService;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

/**
 * vip购买历史记录Controller
 * 
 * @author feitu
 * @date 2024-01-10
 */
@RestController
@RequestMapping("/individuation/userviplog")
public class IndividuationUserVipLogController extends BaseController
{
    @Autowired
    private IIndividuationUserVipLogService individuationUserVipLogService;

    /**
     * 查询vip购买历史记录列表
     */
    @PreAuthorize("@ss.hasPermi('individuation:userviplog:list')")
    @GetMapping("/list")
    public TableDataInfo list(IndividuationUserVipLog individuationUserVipLog)
    {
        startPage();
        List<IndividuationUserVipLog> list = individuationUserVipLogService.selectIndividuationUserVipLogList(individuationUserVipLog);
        return getDataTable(list);
    }

    /**
     * 导出vip购买历史记录列表
     */
    @PreAuthorize("@ss.hasPermi('individuation:userviplog:export')")
    @Log(title = "vip购买历史记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, IndividuationUserVipLog individuationUserVipLog)
    {
        List<IndividuationUserVipLog> list = individuationUserVipLogService.selectIndividuationUserVipLogList(individuationUserVipLog);
        ExcelUtil<IndividuationUserVipLog> util = new ExcelUtil<IndividuationUserVipLog>(IndividuationUserVipLog.class);
        util.exportExcel(response, list, "vip购买历史记录数据");
    }

    /**
     * 获取vip购买历史记录详细信息
     */
    @PreAuthorize("@ss.hasPermi('individuation:userviplog:query')")
    @GetMapping(value = "/{userVipId}")
    public AjaxResult getInfo(@PathVariable("userVipId") Long userVipId)
    {
        return success(individuationUserVipLogService.selectIndividuationUserVipLogByUserVipId(userVipId));
    }

    /**
     * 新增vip购买历史记录
     */
    @PreAuthorize("@ss.hasPermi('individuation:userviplog:add')")
    @Log(title = "vip购买历史记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody IndividuationUserVipLog individuationUserVipLog)
    {
        return toAjax(individuationUserVipLogService.insertIndividuationUserVipLog(individuationUserVipLog));
    }

    /**
     * 修改vip购买历史记录
     */
    @PreAuthorize("@ss.hasPermi('individuation:userviplog:edit')")
    @Log(title = "vip购买历史记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody IndividuationUserVipLog individuationUserVipLog)
    {
        return toAjax(individuationUserVipLogService.updateIndividuationUserVipLog(individuationUserVipLog));
    }

    /**
     * 删除vip购买历史记录
     */
    @PreAuthorize("@ss.hasPermi('individuation:userviplog:remove')")
    @Log(title = "vip购买历史记录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{userVipIds}")
    public AjaxResult remove(@PathVariable Long[] userVipIds)
    {
        return toAjax(individuationUserVipLogService.deleteIndividuationUserVipLogByUserVipIds(userVipIds));
    }
}
