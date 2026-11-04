package com.feitu.broadcast.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.feitu.broadcast.domain.vo.BroadcastLabelVo;
import com.feitu.broadcast.service.IBroadcastLabelService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiOperation;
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
import com.feitu.broadcast.domain.BroadcastLabel;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

/**
 * 标签Controller
 * 
 * @author LJ
 * @date 2023-10-19
 */
@RestController
@RequestMapping("/broadcast/label")
public class BroadcastLabelController extends BaseController
{
    @Autowired
    private IBroadcastLabelService broadcastLabelService;

    /**
     * 查询标签列表
     */
    @GetMapping("/list")
    public TableDataInfo list(BroadcastLabel broadcastLabel)
    {
        startPage();
        List<BroadcastLabel> list = broadcastLabelService.selectBroadcastLabelList(broadcastLabel);
        return getDataTable(list);
    }

    /**
     * 导出标签列表
     */
    @PreAuthorize("@ss.hasPermi('broadcast:label:export')")
    @Log(title = "标签", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BroadcastLabel broadcastLabel)
    {
        List<BroadcastLabel> list = broadcastLabelService.selectBroadcastLabelList(broadcastLabel);
        ExcelUtil<BroadcastLabel> util = new ExcelUtil<BroadcastLabel>(BroadcastLabel.class);
        util.exportExcel(response, list, "标签数据");
    }

    /**
     * 获取标签详细信息
     */
    @PreAuthorize("@ss.hasPermi('broadcast:label:query')")
    @GetMapping(value = "/{labelId}")
    public AjaxResult getInfo(@PathVariable("labelId") Long labelId)
    {
        return success(broadcastLabelService.selectBroadcastLabelByLabelId(labelId));
    }

    /**
     * 新增标签
     */
    @PreAuthorize("@ss.hasPermi('broadcast:label:add')")
    @Log(title = "标签", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BroadcastLabel broadcastLabel)
    {
        return toAjax(broadcastLabelService.insertBroadcastLabel(broadcastLabel));
    }

    /**
     * 修改标签
     */
    @PreAuthorize("@ss.hasPermi('broadcast:label:edit')")
    @Log(title = "标签", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BroadcastLabel broadcastLabel)
    {
        return toAjax(broadcastLabelService.updateBroadcastLabel(broadcastLabel));
    }


    /**
     * 通过标签获取房间列表
     */
    @ApiImplicitParam(name = "labelId", value = "标签Id",defaultValue="952717", required = true, dataType = "Long", paramType = "path", dataTypeClass = Long.class)
    @GetMapping("/findLabelByRoom/{labelId}")
    public AjaxResult findLabelByRoom(@PathVariable Long labelId)
    {
        BroadcastLabel broadcastLabel=  broadcastLabelService.findLabelByRoom(labelId);
        return success(broadcastLabel);
    }
    /**
     * 删除标签
     */
    @PreAuthorize("@ss.hasPermi('broadcast:label:remove')")
    @Log(title = "标签", businessType = BusinessType.DELETE)
	@DeleteMapping("/{labelIds}")
    public AjaxResult remove(@PathVariable List<Long>  labelIds)
    {
        return toAjax(broadcastLabelService.deleteBroadcastLabelByLabelIds(labelIds));
    }
}
