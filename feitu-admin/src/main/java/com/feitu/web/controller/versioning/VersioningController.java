package com.feitu.web.controller.versioning;

import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.enums.BusinessType;
import com.feitu.system.domain.Versioning;
import com.feitu.system.service.IVersioningService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/versioning")
public class VersioningController  extends BaseController {
    @Autowired
    private IVersioningService versioningService;

    @GetMapping
    public AjaxResult getVersioning(){
        return AjaxResult.success(versioningService.getVersioning());
    }

    @PreAuthorize("@ss.hasPermi('system:versioning:add')")
    @Log(title = "版本管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Versioning versioning)
    {
        return toAjax(versioningService.insertVersioning(versioning));
    }
}
