package com.feitu.broadcast.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.feitu.common.utils.SecurityUtils;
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
import com.feitu.broadcast.domain.BroadcastPrompt;
import com.feitu.broadcast.service.IBroadcastPromptService;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

/**
 * 提示语Controller
 * 
 * @author LJ
 * @date 2023-10-14
 */
@RestController
@RequestMapping("/broadcast/prompt")
public class BroadcastPromptController extends BaseController
{
    @Autowired
    private IBroadcastPromptService broadcastPromptService;

    /**
     * 查询提示语列表
     */
    @PreAuthorize("@ss.hasPermi('broadcast:prompt:list')")
    @GetMapping("/list")
    public TableDataInfo list(BroadcastPrompt broadcastPrompt)
    {
        startPage();
        List<BroadcastPrompt> list = broadcastPromptService.selectBroadcastPromptList(broadcastPrompt);
        return getDataTable(list);
    }

    /**
     * 导出提示语列表
     */
    @PreAuthorize("@ss.hasPermi('broadcast:prompt:export')")
    @Log(title = "提示语", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BroadcastPrompt broadcastPrompt)
    {
        List<BroadcastPrompt> list = broadcastPromptService.selectBroadcastPromptList(broadcastPrompt);
        ExcelUtil<BroadcastPrompt> util = new ExcelUtil<BroadcastPrompt>(BroadcastPrompt.class);
        util.exportExcel(response, list, "提示语数据");
    }

    /**
     * 获取提示语详细信息
     */
    @PreAuthorize("@ss.hasPermi('broadcast:prompt:query')")
    @GetMapping(value = "/{promeptId}")
    public AjaxResult getInfo(@PathVariable("promeptId") Long promeptId)
    {
        return success(broadcastPromptService.selectBroadcastPromptByPromeptId(promeptId));
    }

    /**
     * 新增提示语
     */
    @PreAuthorize("@ss.hasPermi('broadcast:prompt:add')")
    @Log(title = "提示语", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BroadcastPrompt broadcastPrompt)
    {
        broadcastPrompt.setCreateBy(SecurityUtils.getUserId());
        return toAjax(broadcastPromptService.insertBroadcastPrompt(broadcastPrompt));
    }

    /**
     * 修改提示语
     */
    @PreAuthorize("@ss.hasPermi('broadcast:prompt:edit')")
    @Log(title = "提示语", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BroadcastPrompt broadcastPrompt)
    {
        broadcastPrompt.setUpdateBy(SecurityUtils.getUserId());
        return toAjax(broadcastPromptService.updateBroadcastPrompt(broadcastPrompt));
    }

    /**
     * 删除提示语
     */
    @PreAuthorize("@ss.hasPermi('broadcast:prompt:remove')")
    @Log(title = "提示语", businessType = BusinessType.DELETE)
	@DeleteMapping("/{promeptIds}")
    public AjaxResult remove(@PathVariable Long[] promeptIds)
    {
        return toAjax(broadcastPromptService.deleteBroadcastPromptByPromeptIds(promeptIds));
    }

    /**
     * 修改状态
     */
    @PreAuthorize("@ss.hasPermi('broadcast:prompt:changeStatus')")
    @PutMapping("/changeStatus")
    public AjaxResult changeStatus(@RequestBody BroadcastPrompt broadcastPrompt){
        return toAjax(broadcastPromptService.updateBroadcastPrompt(broadcastPrompt));
    }

}
