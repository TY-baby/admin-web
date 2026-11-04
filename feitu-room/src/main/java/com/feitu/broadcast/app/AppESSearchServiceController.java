package com.feitu.broadcast.app;

import com.feitu.broadcast.domain.BroadcastSerialRequest;
import com.feitu.broadcast.service.IBroadcastSerialRequestService;
import com.feitu.broadcast.service.es.ESSearchService;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.LinkedHashSet;
import java.util.Map;

/**
 * es搜索查询
 *
 * @author LJ
 * @date 2023/11/3
 */
@RestController
@RequestMapping("/app/esSearch")
@Api(tags = "搜索功能")
public class AppESSearchServiceController extends BaseController {
    @Autowired
    public ESSearchService esSearchService;

    /**
     *
     */

    @ApiOperation(value = "搜索功能")
    @GetMapping("/saveRequest")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "search", value = "关键词", required = true),
            @ApiImplicitParam(name = "category", value = "类别（0：综合-1：主播-2：直播）", required = true)
    })
    public AjaxResult saveRequest(String search,String category) throws IOException {
        return success(esSearchService.searchAll(search,category));
    }
    /**
     * 历史搜索
     *
     * @return
     */
    @ApiOperation(value = "历史搜索")
    @GetMapping
    public AjaxResult searchByLive() {
        return success(esSearchService.searchByLive());
    }
    /**
     * 历史搜索
     *
     * @return
     */
    @ApiOperation(value = "清楚历史搜索")
    @DeleteMapping
    public AjaxResult clearLive() {
        return toAjax(esSearchService.clearLive());
    }
    /**
     * 回传历史浏览记录
     */
//    @ApiOperation(value = "浏览记录")
//    @GetMapping
//    public TableDataInfo historyBrowsing() {
//        return getDataTable(esSearchService.historyBrowsing());
//    }
    /**
     * 查看历史浏览
     */

}
