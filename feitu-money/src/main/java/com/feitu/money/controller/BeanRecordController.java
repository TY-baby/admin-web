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
import com.feitu.money.domain.BeanRecord;
import com.feitu.money.service.IBeanRecordService;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

/**
 * 主播收益记录Controller
 * 
 * @author feitu
 * @date 2024-01-31
 */
@RestController
@RequestMapping("/money/BeanRecord")
public class BeanRecordController extends BaseController
{
    @Autowired
    private IBeanRecordService beanRecordService;

    /**
     * 查询主播收益记录列表
     */
    @PreAuthorize("@ss.hasPermi('money:BeanRecord:list')")
    @GetMapping("/list")
    public TableDataInfo list(BeanRecord beanRecord)
    {
        startPage();
        List<BeanRecord> list = beanRecordService.selectBeanRecordList(beanRecord);
        return getDataTable(list);
    }

    /**
     * 导出主播收益记录列表
     */
    @PreAuthorize("@ss.hasPermi('money:BeanRecord:export')")
    @Log(title = "主播收益记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BeanRecord beanRecord)
    {
        List<BeanRecord> list = beanRecordService.selectBeanRecordList(beanRecord);
        ExcelUtil<BeanRecord> util = new ExcelUtil<BeanRecord>(BeanRecord.class);
        util.exportExcel(response, list, "主播收益记录数据");
    }

    /**
     * 获取主播收益记录详细信息
     */
    @PreAuthorize("@ss.hasPermi('money:BeanRecord:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(beanRecordService.selectBeanRecordById(id));
    }

    /**
     * 新增主播收益记录
     */
    @PreAuthorize("@ss.hasPermi('money:BeanRecord:add')")
    @Log(title = "主播收益记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BeanRecord beanRecord)
    {
        return toAjax(beanRecordService.insertBeanRecord(beanRecord));
    }

    /**
     * 修改主播收益记录
     */
    @PreAuthorize("@ss.hasPermi('money:BeanRecord:edit')")
    @Log(title = "主播收益记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BeanRecord beanRecord)
    {
        return toAjax(beanRecordService.updateBeanRecord(beanRecord));
    }

    /**
     * 删除主播收益记录
     */
    @PreAuthorize("@ss.hasPermi('money:BeanRecord:remove')")
    @Log(title = "主播收益记录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(beanRecordService.deleteBeanRecordByIds(ids));
    }
}
