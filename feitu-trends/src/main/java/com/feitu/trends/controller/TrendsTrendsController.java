package com.feitu.trends.controller;

import com.feitu.common.annotation.Log;
import com.feitu.common.annotation.RepeatSubmit;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.common.enums.BusinessType;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.trends.domain.TrendsTrends;
import com.feitu.trends.domain.dto.LikeDTO;
import com.feitu.trends.domain.dto.TrendsDTO;
import com.feitu.trends.service.ITrendsTrendsService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.aspectj.weaver.loadtime.Aj;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;
import java.util.Map;

/**
 * 动态Controller
 *
 * @author feitu
 * @date 2023-10-25
 */
@RestController
@RequestMapping("/trends/trends")
@Api(tags = "动态")
public class TrendsTrendsController extends BaseController
{
    @Autowired
    private ITrendsTrendsService trendsTrendsService;

    /**
     * 查询动态列表
     */
    @PreAuthorize("@ss.hasPermi('trends:trends:list')")
    @GetMapping("/list")
    public TableDataInfo list(TrendsTrends trendsTrends)
    {
        startPage();
        List<TrendsTrends> list = trendsTrendsService.selectTrendsTrendsList(trendsTrends);
        return getDataTable(list);
    }

    /**
     * 导出动态列表
     */
    @PreAuthorize("@ss.hasPermi('trends:trends:export')")
    @Log(title = "动态", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TrendsTrends trendsTrends)
    {
        List<TrendsTrends> list = trendsTrendsService.selectTrendsTrendsList(trendsTrends);
        ExcelUtil<TrendsTrends> util = new ExcelUtil<TrendsTrends>(TrendsTrends.class);
        util.exportExcel(response, list, "动态数据");
    }

    /**
     * 获取动态详细信息
     */
    @PreAuthorize("@ss.hasPermi('trends:trends:query')")
    @GetMapping(value = "/{trendsId}")
    public AjaxResult getInfo(@PathVariable("trendsId") Long trendsId)
    {
        return success(trendsTrendsService.selectTrendsTrendsByTrendsId(trendsId));
    }

    /**
     * 新增动态
     */
    @PreAuthorize("@ss.hasPermi('trends:trends:add')")
    @Log(title = "动态", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TrendsTrends trendsTrends)
    {
        return toAjax(trendsTrendsService.insertTrendsTrends(trendsTrends));
    }

    /**
     * 修改动态
     */
    @PreAuthorize("@ss.hasPermi('trends:trends:edit')")
    @Log(title = "动态", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TrendsTrends trendsTrends)
    {
        return toAjax(trendsTrendsService.updateTrendsTrends(trendsTrends));
    }

    /**
     * 删除动态
     */
    @PreAuthorize("@ss.hasPermi('trends:trends:remove')")
    @Log(title = "动态", businessType = BusinessType.DELETE)
	@DeleteMapping("/{trendsIds}")
    public AjaxResult remove(@PathVariable Long[] trendsIds)
    {
        return toAjax(trendsTrendsService.deleteTrendsTrendsByTrendsIds(trendsIds));
    }


    /**
     * 动态发布
     * @param trendsDTO
     * @return    @ApiImplicitParams({
     *             @ApiImplicitParam(name = "shopPrice", value = "装扮价格", dataType = "Long", dataTypeClass = Long.class),
     *             @ApiImplicitParam(name = "id", value = "装扮id", dataType = "Long", dataTypeClass = Long.class),
     *             @ApiImplicitParam(name = "categoryId", value = "装扮类型id", dataType = "Long", dataTypeClass = Long.class),
     *             @ApiImplicitParam(name = "shopLifespan", value = "有效期", dataType = "String", dataTypeClass = String.class)
     *     })
     */
    @PostMapping("/releaseTrends")
    @ApiOperation("发布动态")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "content",value = "文本内容",dataType = "String",dataTypeClass = String.class),
            @ApiImplicitParam(name = "list",value = "图片列表",dataType = "Array",dataTypeClass = List.class)
    })
    @RepeatSubmit(message = "请求过于频繁",interval = 1000)
    public AjaxResult release(@RequestBody TrendsDTO trendsDTO){
        System.out.println(trendsDTO);
        return AjaxResult.success(trendsTrendsService.release(trendsDTO));
    }

    /**
     * 查询动态列表
     * @param trendsDTO
     * @return
     */
    @GetMapping("/getTrends")
    @ApiOperation("动态列表")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "pageNums",value = "页码",required = true,dataType = "Integer",dataTypeClass = Integer.class),
            @ApiImplicitParam(name = "pageSizes",value = "条数",required = true,dataType = "Integer",dataTypeClass = Integer.class),
    })
    @RepeatSubmit(message = "请求过于频繁",interval = 1000)
    public AjaxResult trendsSelect(TrendsDTO trendsDTO){
        Map<String,Object> trendsTrends = trendsTrendsService.trendsSelect(trendsDTO);
        return AjaxResult.success(trendsTrends);
    }

    /**
     * 获取评论列表
     * @param
     * @return
     */
    @GetMapping("/getComments")
    @ApiOperation("评论列表")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "pageNums",value = "页码",required = true,dataType = "Integer",dataTypeClass = Integer.class),
            @ApiImplicitParam(name = "pageSizes",value = "条数(不大于30)",required = true,dataType = "Integer",dataTypeClass = Integer.class),
            @ApiImplicitParam(name = "trendsId",value = "动态id",required = true,dataType = "Long",dataTypeClass = Long.class)
    })
    @RepeatSubmit(message = "请求过于频繁",interval = 1000)
    public AjaxResult trendsCommentSelect(TrendsDTO trendsDTO){
        Map<String,Object> trendsComments = trendsTrendsService.trendsCommentSelect(trendsDTO);
        return AjaxResult.success(trendsComments);
    }
    @GetMapping("/getRepliesInfo")
    @ApiOperation("回复详情")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "pageNums",value = "页码",required = true,dataType = "Integer",dataTypeClass = Integer.class),
            @ApiImplicitParam(name = "pageSizes",value = "条数(不大于30)",required = true,dataType = "Integer",dataTypeClass = Integer.class),
            @ApiImplicitParam(name = "commentId",value = "评论id",required = true,dataType = "Long",dataTypeClass = Long.class)
    })
    @RepeatSubmit(message = "请求过于频繁",interval = 1000)
    public AjaxResult repliesInfo(TrendsDTO trendsDTO){
        Map<String,Object> trendsComment =  trendsTrendsService.repliesInfo(trendsDTO);
        return AjaxResult.success(trendsComment);
    }



    /**
     * 对动态/评论/回复点赞
     * @param likeDTO
     * @return
     */
    @PostMapping("/trendsLike")
    @ApiOperation("点赞(3选一)")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "trendsId",value = "动态id",dataType = "Long",dataTypeClass = Long.class),
            @ApiImplicitParam(name = "commentId",value = "评论id",dataType = "Long",dataTypeClass = Long.class),
            @ApiImplicitParam(name = "replyId",value = "回复id",dataType = "Long",dataTypeClass = Long.class),
            @ApiImplicitParam(name = "like",value = "点赞(0=取消点赞,1=点赞)",required = true,dataType = "Long",dataTypeClass = Long.class),
    })
    @RepeatSubmit(message = "请求过于频繁",interval = 1000)
    @Log(title = "点赞", businessType = BusinessType.UPDATE)
    public AjaxResult trendsTrendsLike(@RequestBody LikeDTO likeDTO){
        return toAjax(trendsTrendsService.trendsTrendsLike(likeDTO));
    }


    @PostMapping("/releaseComment")
    @ApiOperation("发布评论")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "content",value = "文本内容",dataType = "String",dataTypeClass = String.class),
            @ApiImplicitParam(name = "list",value = "图片列表",dataType = "Array",dataTypeClass = List.class),
            @ApiImplicitParam(name = "trendsId",value = "动态id",required = true, dataType = "Long",dataTypeClass = Long.class),
    })
    @RepeatSubmit(message = "请求过于频繁",interval = 1000)
    public AjaxResult comment(@RequestBody TrendsDTO trendsDTO){
        return AjaxResult.success(trendsTrendsService.comment(trendsDTO));
    }
    @PostMapping("/releaseReply")
    @ApiOperation("回复")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "content",value = "文本内容",dataType = "String",dataTypeClass = String.class),
            @ApiImplicitParam(name = "list",value = "图片列表",dataType = "Array",dataTypeClass = List.class),
            @ApiImplicitParam(name = "commentId",value = "评论id",required = true, dataType = "Long",dataTypeClass = Long.class),
            @ApiImplicitParam(name = "trendsId",value = "动态",required = true, dataType = "Long",dataTypeClass = Long.class),
            @ApiImplicitParam(name = "userId",value = "评论哪个用户的id",required = true, dataType = "Long",dataTypeClass = Long.class),
    })
    @RepeatSubmit(message = "请求过于频繁",interval = 1000)
    public AjaxResult releaseReply(@RequestBody TrendsDTO trendsDTO){
        System.out.println(trendsDTO);
        return AjaxResult.success(trendsTrendsService.releaseReply(trendsDTO));
    }
    @PostMapping("/deleteTrends")
    @ApiOperation("删除动态，评论，回复")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "trendsId",value = "动态id",dataType = "Long",dataTypeClass = Long.class),
            @ApiImplicitParam(name = "commentId",value = "评论id",dataType = "Long",dataTypeClass = Long.class),
            @ApiImplicitParam(name = "replieId",value = "回复id",dataType = "Long",dataTypeClass = Long.class),
    })
    @RepeatSubmit(message = "请求过于频繁",interval = 1000)
    public AjaxResult deleteTrends(@RequestBody TrendsDTO trendsDTO){
        return success(trendsTrendsService.deleteTrends(trendsDTO));
    }

    @GetMapping("/trendsNumber")
    public AjaxResult trendsNumber(Long userId){
        return success(trendsTrendsService.trendsNumber(userId));
    }

}
