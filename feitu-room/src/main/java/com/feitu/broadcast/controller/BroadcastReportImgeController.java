package com.feitu.broadcast.controller;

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
import com.feitu.broadcast.domain.BroadcastReportImge;
import com.feitu.broadcast.service.IBroadcastReportImgeService;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

/**
 * 房间举报图片管理Controller
 * 
 * @author LJ
 * @date 2023-12-28
 */
@RestController
@RequestMapping("/broadcast/imge")
public class BroadcastReportImgeController extends BaseController
{
    @Autowired
    private IBroadcastReportImgeService broadcastReportImgeService;

    /**
     * 查询房间举报图片管理列表
     */
    @PreAuthorize("@ss.hasPermi('broadcast:imge:list')")
    @GetMapping("/list")
    public TableDataInfo list(BroadcastReportImge broadcastReportImge)
    {
        startPage();
        List<BroadcastReportImge> list = broadcastReportImgeService.selectBroadcastReportImgeList(broadcastReportImge);
        return getDataTable(list);
    }

    /**
     * 导出房间举报图片管理列表
     */
    @PreAuthorize("@ss.hasPermi('broadcast:imge:export')")
    @Log(title = "房间举报图片管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BroadcastReportImge broadcastReportImge)
    {
        List<BroadcastReportImge> list = broadcastReportImgeService.selectBroadcastReportImgeList(broadcastReportImge);
        ExcelUtil<BroadcastReportImge> util = new ExcelUtil<BroadcastReportImge>(BroadcastReportImge.class);
        util.exportExcel(response, list, "房间举报图片管理数据");
    }

    /**
     * 获取房间举报图片管理详细信息
     */
    @PreAuthorize("@ss.hasPermi('broadcast:imge:query')")
    @GetMapping(value = "/{imgeId}")
    public AjaxResult getInfo(@PathVariable("imgeId") Long imgeId)
    {
        return success(broadcastReportImgeService.selectBroadcastReportImgeByImgeId(imgeId));
    }

    /**
     * 新增房间举报图片管理
     */
    @PreAuthorize("@ss.hasPermi('broadcast:imge:add')")
    @Log(title = "房间举报图片管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BroadcastReportImge broadcastReportImge)
    {
        return toAjax(broadcastReportImgeService.insertBroadcastReportImge(broadcastReportImge));
    }

    /**
     * 修改房间举报图片管理
     */
    @PreAuthorize("@ss.hasPermi('broadcast:imge:edit')")
    @Log(title = "房间举报图片管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BroadcastReportImge broadcastReportImge)
    {
        return toAjax(broadcastReportImgeService.updateBroadcastReportImge(broadcastReportImge));
    }

    /**
     * 删除房间举报图片管理
     */
    @PreAuthorize("@ss.hasPermi('broadcast:imge:remove')")
    @Log(title = "房间举报图片管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{imgeIds}")
    public AjaxResult remove(@PathVariable Long[] imgeIds)
    {
        return toAjax(broadcastReportImgeService.deleteBroadcastReportImgeByImgeIds(imgeIds));
    }
}
