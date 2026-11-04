package com.feitu.individuation.app;

import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.common.enums.BusinessType;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.individuation.domain.IndividuationGuardianship;
import com.feitu.individuation.service.IIndividuationGuardianshipService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import javax.validation.constraints.NotBlank;
import java.util.List;

/**
 * 青少年监护模式Controller
 * 
 * @author LJ
 * @date 2024-01-04
 */
@RestController
@RequestMapping("/app/guardianship")
@Validated
@Api(tags = "青少年监护模式")
public class AppIndividuationGuardianshipController extends BaseController
{
    @Autowired
    private IIndividuationGuardianshipService individuationGuardianshipService;

    /**
     * 开启青少年监护模式
     */
    @ApiOperation("开启青少年监护模式")
    @Log(title = "青少年监护模式", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody @Validated IndividuationGuardianship individuationGuardianship)
    {
        return toAjax(individuationGuardianshipService.insertIndividuationGuardianship(individuationGuardianship));
    }

    /**
     * 关闭青少年模式
     */
    @ApiOperation("关闭青少年模式")
    @Log(title = "关闭青少年模式", businessType = BusinessType.UPDATE)
    @PutMapping("/{password}")
    public AjaxResult edit(@PathVariable("password") @NotBlank(message = "请回传密码") String password)
    {
        return toAjax(individuationGuardianshipService.close(password));
    }


    /**
     * 上线40分钟需重新输入监护密码
     */
    @ApiOperation("解除限制")
    @Log(title = "解除限制", businessType = BusinessType.UPDATE)
    @PutMapping("/again")
    public AjaxResult again(@RequestBody IndividuationGuardianship individuationGuardianship)
    {
        return toAjax(individuationGuardianshipService.again(individuationGuardianship));
    }


    /**
     * 获取青少年模式开启状态（0：关闭，1：开启，2：请输入监护密码）
     */
    @ApiOperation("获取当前用户青少年模式开启状态")
    @Log(title = "获取当前用户青少年模式开启状态（0：关闭，1：开启，2：请输入监护密码）", businessType = BusinessType.UPDATE)
    @GetMapping("/getStatus")
    public AjaxResult getStatus()
    {
        return success(individuationGuardianshipService.getStatus());
    }

}
