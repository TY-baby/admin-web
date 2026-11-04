package com.feitu.audio.controller;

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
import com.feitu.audio.domain.FeituAudioKind;
import com.feitu.audio.service.IFeituAudioKindService;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

/**
 * 录音类型Controller
 * 
 * @author feitu
 * @date 2024-02-21
 */
@RestController
@RequestMapping("/audio/kind")
public class FeituAudioKindController extends BaseController
{
    @Autowired
    private IFeituAudioKindService feituAudioKindService;

    /**
     * 查询录音类型列表
     */
    @PreAuthorize("@ss.hasPermi('audio:kind:list')")
    @GetMapping("/list")
    public TableDataInfo list(FeituAudioKind feituAudioKind)
    {
        startPage();
        List<FeituAudioKind> list = feituAudioKindService.selectFeituAudioKindList(feituAudioKind);
        return getDataTable(list);
    }

    /**
     * 导出录音类型列表
     */
    @PreAuthorize("@ss.hasPermi('audio:kind:export')")
    @Log(title = "录音类型", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, FeituAudioKind feituAudioKind)
    {
        List<FeituAudioKind> list = feituAudioKindService.selectFeituAudioKindList(feituAudioKind);
        ExcelUtil<FeituAudioKind> util = new ExcelUtil<FeituAudioKind>(FeituAudioKind.class);
        util.exportExcel(response, list, "录音类型数据");
    }

    /**
     * 获取录音类型详细信息
     */
    @PreAuthorize("@ss.hasPermi('audio:kind:query')")
    @GetMapping(value = "/{audioKindId}")
    public AjaxResult getInfo(@PathVariable("audioKindId") Long audioKindId)
    {
        return success(feituAudioKindService.selectFeituAudioKindByAudioKindId(audioKindId));
    }

    /**
     * 新增录音类型
     */
    @PreAuthorize("@ss.hasPermi('audio:kind:add')")
    @Log(title = "录音类型", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody FeituAudioKind feituAudioKind)
    {
        return toAjax(feituAudioKindService.insertFeituAudioKind(feituAudioKind));
    }

    /**
     * 修改录音类型
     */
    @PreAuthorize("@ss.hasPermi('audio:kind:edit')")
    @Log(title = "录音类型", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody FeituAudioKind feituAudioKind)
    {
        return toAjax(feituAudioKindService.updateFeituAudioKind(feituAudioKind));
    }

    /**
     * 删除录音类型
     */
    @PreAuthorize("@ss.hasPermi('audio:kind:remove')")
    @Log(title = "录音类型", businessType = BusinessType.DELETE)
	@DeleteMapping("/{audioKindIds}")
    public AjaxResult remove(@PathVariable Long[] audioKindIds)
    {
        return toAjax(feituAudioKindService.deleteFeituAudioKindByAudioKindIds(audioKindIds));
    }
}
