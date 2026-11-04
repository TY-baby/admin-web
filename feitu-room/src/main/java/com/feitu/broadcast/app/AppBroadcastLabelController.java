package com.feitu.broadcast.app;

import com.feitu.broadcast.domain.BroadcastLabel;
import com.feitu.broadcast.domain.vo.BroadcastLabelVo;
import com.feitu.broadcast.service.IBroadcastLabelService;
import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.common.enums.BusinessType;
import com.feitu.common.utils.poi.ExcelUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 标签Controller
 * 
 * @author LJ
 * @date 2023-10-19
 */
@RestController
@RequestMapping("/app/label")
@Api(tags="标签")
public class AppBroadcastLabelController extends BaseController
{
    @Autowired
    private IBroadcastLabelService broadcastLabelService;

    /**
     * 查询标签列表
     */
    @ApiOperation(value="标签列表")
    @GetMapping("/list")
    public AjaxResult list(BroadcastLabel broadcastLabel)
    {
        List<BroadcastLabel> list = broadcastLabelService.selectBroadcastLabelList(broadcastLabel);
        return success(list);
    }
    /**
     * 通过标签获取房间列表
     */
    @ApiOperation(value="通过标签获取房间列表")
    @ApiImplicitParam(name = "labelId", value = "标签Id",defaultValue="952717", required = true, dataType = "Long", paramType = "path", dataTypeClass = Long.class)
    @GetMapping("/findLabelByRoom/{labelId}")
    public AjaxResult findLabelByRoom(@PathVariable Long labelId)
    {
        BroadcastLabel broadcastLabel=  broadcastLabelService.findLabelByRoom(labelId);
        return success(broadcastLabel);
    }






}
