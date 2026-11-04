package com.feitu.titivate.controller;

import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.domain.entity.SysUserInformation;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.common.domain.AttireMyattire;
import com.feitu.common.enums.BusinessType;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.titivate.domain.dto.AttireMyAttireDTO;
import com.feitu.titivate.service.IAttireMyattireService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 我的装扮Controller
 *
 * @author feitu
 * @date 2023-10-12
 */
@RestController
@RequestMapping("/titivate/myattire")
@Api(tags = "我的装扮")
public class AttireMyattireController extends BaseController {
    @Autowired
    private IAttireMyattireService attireMyattireService;


    /**
     * 查询我的装扮列表
     */
    @PreAuthorize("@ss.hasPermi('titivate:myattire:list')")
    @GetMapping("/list")
    public TableDataInfo list(AttireMyattire attireMyattire) {
        startPage();
        List<AttireMyattire> list = attireMyattireService.selectAttireMyattireList(attireMyattire);
        return getDataTable(list);
    }

    /**
     * 导出我的装扮列表
     */
    @PreAuthorize("@ss.hasPermi('titivate:myattire:export')")
    @Log(title = "我的装扮", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, AttireMyattire attireMyattire) {
        List<AttireMyattire> list = attireMyattireService.selectAttireMyattireList(attireMyattire);
        ExcelUtil<AttireMyattire> util = new ExcelUtil<AttireMyattire>(AttireMyattire.class);
        util.exportExcel(response, list, "我的装扮数据");
    }

    /**
     * 获取我的装扮详细信息
     */
    @PreAuthorize("@ss.hasPermi('titivate:myattire:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(attireMyattireService.selectAttireMyattireById(id));
    }

    /**
     * 新增我的装扮
     */
    @PreAuthorize("@ss.hasPermi('titivate:myattire:add')")
    @Log(title = "我的装扮", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody AttireMyattire attireMyattire) {
        return toAjax(attireMyattireService.insertAttireMyattire(attireMyattire));
    }

    /**
     * 修改我的装扮
     */
    @PreAuthorize("@ss.hasPermi('titivate:myattire:edit')")
    @Log(title = "我的装扮", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody AttireMyattire attireMyattire) {
        return toAjax(attireMyattireService.updateAttireMyattire(attireMyattire));
    }

    /**
     * 删除我的装扮
     */
    @PreAuthorize("@ss.hasPermi('titivate:myattire:remove')")
    @Log(title = "我的装扮", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(attireMyattireService.deleteAttireMyattireByIds(ids));
    }


    @Log(title = "使用装扮", businessType = BusinessType.UPDATE)
    @PostMapping("/use")
//    @RepeatSubmit(interval = 2000,message = "请求过于频繁")
    @ApiOperation("装备我的装扮")
    public AjaxResult use(@RequestBody AttireMyAttireDTO myAttireId) {
        SysUserInformation use = attireMyattireService.use(myAttireId);
        return AjaxResult.success(use);
    }
    @ApiOperation("我的装扮列表")
    @GetMapping("/myAttireList/{type}")
    @ApiImplicitParam(name = "type", value = "类型", required = true, dataType = "int", paramType = "path", dataTypeClass = Long.class)
    public AjaxResult myAttireList(@PathVariable("type") Long type) {
        return AjaxResult.success(attireMyattireService.myAttireList(type));
    }

    @PostMapping("/cancellation")
    @ApiOperation("取消装扮")
    public AjaxResult cancellation() {
        attireMyattireService.cancellation();
        return AjaxResult.success();
    }

}

