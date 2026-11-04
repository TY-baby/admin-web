package com.feitu.noble.controller;

import com.alibaba.fastjson2.JSONObject;
import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.common.enums.BusinessType;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.noble.domain.NobleNoble;
import com.feitu.noble.service.INobleNobleService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;
import java.util.Objects;

/**
 * 贵族Controller
 *
 * @author feitu
 * @date 2023-11-03
 */
@RestController
@RequestMapping("/noble/noble")
@Api(tags = "贵族中心")
public class NobleNobleController extends BaseController
{
    @Autowired
    private INobleNobleService nobleNobleService;

    /**
     * 查询贵族列表
     */
    @PreAuthorize("@ss.hasPermi('noble:noble:list')")
    @GetMapping("/list")
    public TableDataInfo list(NobleNoble nobleNoble)
    {
        startPage();
        List<NobleNoble> list = nobleNobleService.selectNobleNobleList(nobleNoble);
        return getDataTable(list);
    }

    /**
     * 导出贵族列表
     */
    @PreAuthorize("@ss.hasPermi('noble:noble:export')")
    @Log(title = "贵族", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, NobleNoble nobleNoble)
    {
        List<NobleNoble> list = nobleNobleService.selectNobleNobleList(nobleNoble);
        ExcelUtil<NobleNoble> util = new ExcelUtil<NobleNoble>(NobleNoble.class);
        util.exportExcel(response, list, "贵族数据");
    }

    /**
     * 获取贵族详细信息
     */
    @PreAuthorize("@ss.hasPermi('noble:noble:query')")
    @GetMapping(value = "/{nobleId}")
    public AjaxResult getInfo(@PathVariable("nobleId") Long nobleId)
    {
        return success(nobleNobleService.selectNobleNobleByNobleId(nobleId));
    }

    /**
     * 新增贵族
     */
    @PreAuthorize("@ss.hasPermi('noble:noble:add')")
    @Log(title = "贵族", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody NobleNoble nobleNoble)
    {
        return toAjax(nobleNobleService.insertNobleNoble(nobleNoble));
    }

    /**
     * 修改贵族
     */
    @PreAuthorize("@ss.hasPermi('noble:noble:edit')")
    @Log(title = "贵族", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody NobleNoble nobleNoble)
    {
        return toAjax(nobleNobleService.updateNobleNoble(nobleNoble));
    }

    /**
     * 删除贵族
     */
    @PreAuthorize("@ss.hasPermi('noble:noble:remove')")
    @Log(title = "贵族", businessType = BusinessType.DELETE)
	@DeleteMapping("/{nobleIds}")
    public AjaxResult remove(@PathVariable Long[] nobleIds)
    {
        return toAjax(nobleNobleService.deleteNobleNobleByNobleIds(nobleIds));
    }

    /**
     * 购买贵族(app)
     * @return
     */
    @PostMapping("/purchaseNoble")
    @ApiImplicitParam(name = "nobleId", value = "贵族id", dataType = "Long", dataTypeClass = Long.class)
    public AjaxResult purchaseNoble(@RequestBody String nobleId){
        JSONObject object = JSONObject.parseObject(nobleId);
        return toAjax(nobleNobleService.purchaseNoble(object.getLong("nobleId")));
    }

    /**
     * app展示
     * @return
     */
    @ApiOperation("贵族展示")
    @GetMapping("/userNoble")
    public AjaxResult userNoble(Long userId){
        if(Objects.isNull(userId)){
            userId = SecurityUtils.getUserId();
        }
        return AjaxResult.success(nobleNobleService.userNoble(userId));
    }

    /**
     * 贵族列表list
     * @return
     */
    @GetMapping("/getNobleList")
    public AjaxResult getNobleList(){
        return AjaxResult.success(nobleNobleService.getNobleList());
    }

    /**
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/12/22 11:43
     *  \* @Author Predator
     *  \* @Description
     *  \*  获取自己贵族特效
     **/
    @GetMapping("/getNode")
    public AjaxResult getNode(){
        NobleNoble node = nobleNobleService.getNode();
        return Objects.nonNull(node) ? success(node):error("没有贵族！");
    }

    @GetMapping("/getNoble/{nobleId}")
    public AjaxResult getNoble(@PathVariable("nobleId") Long nobleId)
    {
        return success(nobleNobleService.selectNobleNobleByNobleId(nobleId));
    }
}
