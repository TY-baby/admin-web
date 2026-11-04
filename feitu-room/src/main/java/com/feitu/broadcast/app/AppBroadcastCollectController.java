package com.feitu.broadcast.app;

import com.feitu.broadcast.domain.BroadcastCollect;
import com.feitu.broadcast.domain.dto.BroadcastCollectDto;
import com.feitu.broadcast.domain.vo.BroadcastCollectVo;
import com.feitu.broadcast.service.IBroadcastCollectService;
import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.common.enums.BusinessType;
import com.feitu.common.utils.poi.ExcelUtil;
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

/**
 * 收藏Controller
 * 
 * @author LJ
 * @date 2023-10-14
 */
@RestController
@RequestMapping("/app/collect")
@Api(tags = "收藏")
public class AppBroadcastCollectController extends BaseController
{
    @Autowired
    private IBroadcastCollectService broadcastCollectService;




    /**
     * 修改收藏
     */
    @ApiOperation(value = "收藏/取消收藏")
    @Log(title = "收藏", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody BroadcastCollect broadcastCollect)
    {
        return toAjax(broadcastCollectService.updateBroadcastCollect(broadcastCollect));
    }

    /**
     * 查看收藏
     */
    @ApiOperation(value = "查看收藏")
    @GetMapping
    @ApiImplicitParams({
            @ApiImplicitParam(name = "userId", value = "用户Id",  required = false),
            @ApiImplicitParam(name = "roomId", value = "房间Id",  required = false),
            @ApiImplicitParam(name = "collectType", value = "收藏状态（0-收藏，1-取消收藏）",  required = false),
    })
    public AjaxResult findByCollect( BroadcastCollect broadcastCollect)
    {
        return success(broadcastCollectService.findByCollect(broadcastCollect));
    }
}
