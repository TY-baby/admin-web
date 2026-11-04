package com.feitu.app.controller.system;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.feitu.app.domain.FeituUserFeedback;
import com.feitu.common.utils.poi.ExcelUtil;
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
import com.feitu.app.service.IFeituUserFeedbackService;
import com.feitu.common.core.page.TableDataInfo;

/**
 * 用户反馈Controller
 * 
 * @author feitu
 * @date 2023-12-18
 */
@RestController
@RequestMapping("/feedback/feedback")
public class FeituUserFeedbackController extends BaseController
{
    @Autowired
    private IFeituUserFeedbackService feituUserFeedbackService;

    /**
     * 查询用户反馈列表
     */
    @PreAuthorize("@ss.hasPermi('feedback:feedback:list')")
    @GetMapping("/list")
    public TableDataInfo list(FeituUserFeedback feituUserFeedback)
    {
        startPage();
        List<FeituUserFeedback> list = feituUserFeedbackService.selectFeituUserFeedbackList(feituUserFeedback);
        return getDataTable(list);
    }

    /**
     * 导出用户反馈列表
     */
    @PreAuthorize("@ss.hasPermi('feedback:feedback:export')")
    @Log(title = "用户反馈", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, FeituUserFeedback feituUserFeedback)
    {
        List<FeituUserFeedback> list = feituUserFeedbackService.selectFeituUserFeedbackList(feituUserFeedback);
        ExcelUtil<FeituUserFeedback> util = new ExcelUtil<FeituUserFeedback>(FeituUserFeedback.class);
        util.exportExcel(response, list, "用户反馈数据");
    }

    /**
     * 获取用户反馈详细信息
     */
    @PreAuthorize("@ss.hasPermi('feedback:feedback:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(feituUserFeedbackService.selectFeituUserFeedbackById(id));
    }

    /**
     * 新增用户反馈
     */
    @PreAuthorize("@ss.hasPermi('feedback:feedback:add')")
    @Log(title = "用户反馈", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody FeituUserFeedback feituUserFeedback)
    {
        return toAjax(feituUserFeedbackService.insertFeituUserFeedback(feituUserFeedback));
    }

    /**
     * 修改用户反馈
     */
    @PreAuthorize("@ss.hasPermi('feedback:feedback:edit')")
    @Log(title = "用户反馈", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody FeituUserFeedback feituUserFeedback)
    {
        return toAjax(feituUserFeedbackService.updateFeituUserFeedback(feituUserFeedback));
    }

    /**
     * 删除用户反馈
     */
    @PreAuthorize("@ss.hasPermi('feedback:feedback:remove')")
    @Log(title = "用户反馈", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(feituUserFeedbackService.deleteFeituUserFeedbackByIds(ids));
    }
}
