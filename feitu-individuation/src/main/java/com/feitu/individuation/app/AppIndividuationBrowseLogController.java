package com.feitu.individuation.app;

import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.common.enums.BusinessType;
import com.feitu.common.exception.base.BaseException;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.individuation.domain.IndividuationBrowseLog;
import com.feitu.individuation.domain.IndividuationUserVip;
import com.feitu.individuation.service.IIndividuationBrowseLogService;
import com.feitu.individuation.service.IIndividuationUserVipService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

import static com.feitu.individuation.constant.BaseConstans.GUARDIANSHIP_MESS_3;

/**
 * 浏览痕迹记录Controller
 *
 * @author feitu
 * @date 2024-01-08
 */
@Api(tags = "浏览痕迹记录")
@RestController
@RequestMapping("/app/browse")
public class AppIndividuationBrowseLogController extends BaseController {
    @Autowired
    private IIndividuationBrowseLogService individuationBrowseLogService;
    @Autowired
    private IIndividuationUserVipService individuationUserVipService;

    /**
     * 查看访问记录(结合user_vip表排除vip且开启无痕浏览的用户)
     */
    @ApiOperation("查看访问记录")
    @GetMapping(value = "/getActive/{userId}")
    public AjaxResult getActive(@PathVariable("userId") Long userId) {
        return success(individuationBrowseLogService.getActive(userId));
    }

    /**
     * 查看访客记录(结合user_vip表排除vip且开启无痕浏览的用户)
     */
    @ApiOperation("查看访客记录")
    @GetMapping(value = "/getPassive/{userId}")
    public AjaxResult getPassive(@PathVariable("userId") Long userId) {
        return success(individuationBrowseLogService.getPassive(userId));
    }

    /**
     * 添加访问记录
     */
    @ApiOperation("添加访问记录")
    @Log(title = "浏览痕迹记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody @Validated IndividuationBrowseLog individuationBrowseLog) {
        individuationBrowseLog.setUserActive(SecurityUtils.getUserId());
        return toAjax(individuationBrowseLogService.insertIndividuationBrowseLog(individuationBrowseLog));
    }

    /**
     * 删除某条访问记录
     */
    @ApiOperation("删除浏览痕迹记录")
    @Log(title = "浏览痕迹记录", businessType = BusinessType.DELETE)
    @DeleteMapping
    @ApiImplicitParam(name = "browseId", value = "浏览痕迹记录Id", required = true)
    public AjaxResult deleteById(Long browseId) {
        //判断是否有删除权限
        IndividuationUserVip individuationUserVip = individuationUserVipService.checkNowUserId();
        if (individuationUserVip==null) throw  new BaseException(GUARDIANSHIP_MESS_3);
        return toAjax(individuationBrowseLogService.removeById(browseId));
    }
    /**
     * 判断当前用户是不是vip
     */
    @ApiOperation("判断当前用户是不是vip")
    @GetMapping("/cherkUserIdForVip")
    @ApiImplicitParam(name = "browseId", value = "判断当前用户是不是vip", required = true)
    public AjaxResult cherkUserIdForVip() {
       return success(individuationUserVipService.checkNowUserId());
    }

}
