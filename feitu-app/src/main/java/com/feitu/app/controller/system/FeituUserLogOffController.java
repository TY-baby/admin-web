package com.feitu.app.controller.system;

import com.feitu.app.domain.FeituUserLogOff;
import com.feitu.app.service.IFeituUserLogOffService;
import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.common.enums.BusinessType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 注销审核用户Controller
 *
 * @author feitu
 * @date 2024-01-15
 */
@RestController
@RequestMapping("/logoff/logoff")
public class FeituUserLogOffController extends BaseController {
    @Autowired
    private IFeituUserLogOffService feituUserLogOffService;

    /**
     * 查询注销审核用户
     */
    @PreAuthorize("@ss.hasPermi('logoff:logoff:list')")
    @GetMapping("/list")
    public TableDataInfo list(FeituUserLogOff feituUserLogOff) {
        startPage();
        List<FeituUserLogOff> list = feituUserLogOffService.selectFeituUserList(feituUserLogOff);
        return getDataTable(list);
    }


    /**
     * 查询注销审核用户
     */
    @PreAuthorize("@ss.hasPermi('logoff:logoff:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(feituUserLogOffService.selectFeituUserById(id));
    }


    /**
     * 审核注销审核用户
     */
    @PreAuthorize("@ss.hasPermi('logoff:logoff:edit')")
    @Log(title = "审核注销审核用户", businessType = BusinessType.UPDATE)
    @PutMapping("/{status}/{userId}")
    public AjaxResult edit(@PathVariable("status") String status,
                           @PathVariable("userId") Long userId) {
        return toAjax(feituUserLogOffService.updateFeituUser(status, userId));
    }

}
