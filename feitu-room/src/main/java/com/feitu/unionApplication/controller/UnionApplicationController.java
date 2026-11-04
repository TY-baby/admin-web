package com.feitu.unionApplication.controller;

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
import com.feitu.unionApplication.domain.UnionApplication;
import com.feitu.unionApplication.service.IUnionApplicationService;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

/**
 * 工会申请Controller
 *
 * @author feitu
 * @date 2024-01-28
 */
@RestController
@RequestMapping("/unionApplication/union")
public class UnionApplicationController extends BaseController
{
    @Autowired
    private IUnionApplicationService unionApplicationService;

    /**
     * 查询工会申请列表
     */
    @PreAuthorize("@ss.hasPermi('unionApplication:union:list')")
    @GetMapping("/list")
    public TableDataInfo list(UnionApplication unionApplication)
    {
        startPage();
        List<UnionApplication> list = unionApplicationService.selectUnionApplicationList(unionApplication);
        return getDataTable(list);
    }

    /**
     * 导出工会申请列表
     */
    @PreAuthorize("@ss.hasPermi('unionApplication:union:export')")
    @Log(title = "工会申请", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, UnionApplication unionApplication)
    {
        List<UnionApplication> list = unionApplicationService.selectUnionApplicationList(unionApplication);
        ExcelUtil<UnionApplication> util = new ExcelUtil<UnionApplication>(UnionApplication.class);
        util.exportExcel(response, list, "工会申请数据");
    }

    /**
     * 获取工会申请详细信息
     */
    @PreAuthorize("@ss.hasPermi('unionApplication:union:query')")
    @GetMapping(value = "/{unionApplicationId}")
    public AjaxResult getInfo(@PathVariable("unionApplicationId") String unionApplicationId)
    {
        return success(unionApplicationService.selectUnionApplicationByUnionApplicationId(unionApplicationId));
    }

    /**
     * 新增工会申请
     */
    @PreAuthorize("@ss.hasPermi('unionApplication:union:add')")
    @Log(title = "工会申请", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody UnionApplication unionApplication)
    {
        return toAjax(unionApplicationService.insertUnionApplication(unionApplication));
    }

    /**
     * 修改工会申请
     */
    @PreAuthorize("@ss.hasPermi('unionApplication:union:edit')")
    @Log(title = "工会申请", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody UnionApplication unionApplication)
    {
        return toAjax(unionApplicationService.updateUnionApplication(unionApplication));
    }

    /**
     * 删除工会申请
     */
    @PreAuthorize("@ss.hasPermi('unionApplication:union:remove')")
    @Log(title = "工会申请", businessType = BusinessType.DELETE)
	@DeleteMapping("/{unionApplicationIds}")
    public AjaxResult remove(@PathVariable String[] unionApplicationIds)
    {
        return toAjax(unionApplicationService.deleteUnionApplicationByUnionApplicationIds(unionApplicationIds));
    }

    @PostMapping("/unionApp")
    public AjaxResult unionApp(UnionApplication unionApplication){
        return toAjax(unionApplicationService.unionApp(unionApplication));
    }

}
