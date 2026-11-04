package com.feitu.individuation.app;

import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.common.enums.BusinessType;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.individuation.domain.IndividuationGuardianshipPrompt;
import com.feitu.individuation.service.IIndividuationGuardianshipPromptService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 青少年模式提示语Controller
 * 
 * @author feitu
 * @date 2024-01-04
 */
@RestController
@RequestMapping("/app/prompt")
@Api(tags = "青少年模式提示语")
public class AppIndividuationGuardianshipPromptController extends BaseController
{
    @Autowired
    private IIndividuationGuardianshipPromptService individuationGuardianshipPromptService;

    /**
     * 查询青少年模式提示语列表
     */

    @GetMapping()
    @ApiOperation(value = "获取提示语")
    public AjaxResult list()
    {
        return success(individuationGuardianshipPromptService.getOne());
    }


}
