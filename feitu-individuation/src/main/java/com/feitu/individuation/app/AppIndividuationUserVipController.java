package com.feitu.individuation.app;

import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.common.enums.BusinessType;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.individuation.domain.IndividuationUserVip;
import com.feitu.individuation.service.IIndividuationUserVipService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * vip购买记录Controller
 * 
 * @author feitu
 * @date 2024-01-09
 */
@RestController
@RequestMapping("/app/uservip")
@Api(tags = "vip购买记录")
public class AppIndividuationUserVipController extends BaseController
{
    @Autowired
    private IIndividuationUserVipService individuationUserVipService;
    /**
     * 购买vip
     */
    @Log(title = "购买vip", businessType = BusinessType.INSERT)
    @PostMapping
    @ApiOperation(value = "购买vip")
    public AjaxResult add()
    {
        IndividuationUserVip individuationUserVip=new IndividuationUserVip();
        return toAjax(individuationUserVipService.insertIndividuationUserVip(individuationUserVip));
    }
    /**
     * 开启关闭无痕模式
     */
    @Log(title = "开启关闭无痕模式", businessType = BusinessType.UPDATE)
    @GetMapping()
    @ApiOperation(value = "开启关闭无痕模式")
    public AjaxResult vipSwitch()
    {
        return toAjax(individuationUserVipService.vipSwitch());
    }
    /**
     * 获取无痕模式状态
     */
    @GetMapping("/findSwitchStatus")
    @ApiOperation(value = "获取无痕模式状态")
    public AjaxResult findSwitchStatus()
    {
        return success(individuationUserVipService.findSwitchStatus());
    }

}
