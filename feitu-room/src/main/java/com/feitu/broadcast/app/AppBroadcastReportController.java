package com.feitu.broadcast.app;

import com.feitu.broadcast.domain.BroadcastReport;
import com.feitu.broadcast.domain.dto.BroadcastReportDto;
import com.feitu.broadcast.service.IBroadcastReportService;
import com.feitu.common.annotation.Log;
import com.feitu.common.annotation.RepeatSubmit;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.domain.entity.SysDictData;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.common.enums.BusinessType;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.system.service.ISysDictDataService;
import com.feitu.system.service.ISysDictTypeService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 房间举报Controller
 * 
 * @author LJ
 * @date 2023-12-28
 */
@Api(tags="房间举报")
@RestController
@RequestMapping("/app/report")
public class AppBroadcastReportController extends BaseController
{
    @Autowired
    private IBroadcastReportService broadcastReportService;
    @Autowired
    private ISysDictDataService dictDataService;
    /**
     * 查询房间举报列表
     */
    @GetMapping("/list")
    public AjaxResult list(BroadcastReport broadcastReport)
    {
        List<BroadcastReport> list = broadcastReportService.selectBroadcastReportList(broadcastReport);
        return success(list);
    }

    /**
     * 新增房间举报
     */
    @ApiOperation(value="新增房间举报")
    @PostMapping
    @RepeatSubmit
    public AjaxResult add(@RequestBody BroadcastReportDto broadcastReport)
    {
        return toAjax(broadcastReportService.add(broadcastReport));
    }


    @GetMapping("/lableList")
    @ApiOperation(value="获取字段列表")
    public AjaxResult listAll(SysDictData dictData)
    {
        List<SysDictData> list = dictDataService.selectDictDataList(dictData);
        return success(list);
    }
}
