package com.feitu.app.controller.system;

import com.feitu.app.domain.BroadcastGuildExit;
import com.feitu.app.service.IBroadcastGuildExitService;
import com.feitu.common.annotation.Log;
import com.feitu.common.constant.HttpStatus;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.common.enums.BusinessType;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 退出工会审核Controller
 *
 * @author feitu
 * @date 2024-01-20
 */
@RestController
@RequestMapping("/exit/exit")
public class BroadcastGuildExitController extends BaseController {
    @Autowired
    private IBroadcastGuildExitService broadcastGuildExitService;


    /**
     * 查询退出工会审核列表
     */
    @PreAuthorize("@ss.hasPermi('exit:exit:list')")
    @GetMapping("/list")
    public TableDataInfo list(BroadcastGuildExit broadcastGuildExit) {
        return broadcastGuildExitService.selectBroadcastGuildExitList(broadcastGuildExit);
    }

    /**
     * 获取退出工会审核详细信息
     */
    @PreAuthorize("@ss.hasPermi('exit:exit:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(broadcastGuildExitService.selectBroadcastGuildExitById(id));
    }

    /**
     * 新增退出工会审核
     */
    @PreAuthorize("@ss.hasPermi('exit:exit:add')")
    @Log(title = "退出工会审核", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BroadcastGuildExit broadcastGuildExit) {
        return toAjax(broadcastGuildExitService.insertBroadcastGuildExit(broadcastGuildExit));
    }

    /**
     * 审核退出工会审核
     */
    @PreAuthorize("@ss.hasPermi('exit:exit:edit')")
    @Log(title = "退出工会审核", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BroadcastGuildExit broadcastGuildExit) {
        return toAjax(broadcastGuildExitService.updateBroadcastGuildExit(broadcastGuildExit));
    }

    /**
     * 删除退出工会审核
     */
    @PreAuthorize("@ss.hasPermi('exit:exit:remove')")
    @Log(title = "退出工会审核", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}/{status}")
    public AjaxResult remove(@PathVariable("ids") Long[] ids,
                             @PathVariable("status") String status) {
        return toAjax(broadcastGuildExitService.deleteBroadcastGuildExitByIds(ids,status));
    }

    protected TableDataInfo getDataTable(List<?> listVO, List<?> list) {
        TableDataInfo rspData = new TableDataInfo();
        rspData.setCode(HttpStatus.SUCCESS);
        rspData.setMsg("查询成功");
        rspData.setRows(listVO);
        rspData.setTotal(new PageInfo(list).getTotal());
        return rspData;
    }
}
