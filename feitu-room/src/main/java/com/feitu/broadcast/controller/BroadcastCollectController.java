package com.feitu.broadcast.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.feitu.broadcast.annotation.ChackRoleAnnotation;
import com.feitu.broadcast.domain.dto.BroadcastCollectDto;
import com.feitu.broadcast.domain.vo.BroadcastCollectVo;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.enums.BusinessType;
import com.feitu.broadcast.domain.BroadcastCollect;
import com.feitu.broadcast.service.IBroadcastCollectService;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

/**
 * 收藏Controller
 * 
 * @author LJ
 * @date 2023-10-14
 */
@RestController
@RequestMapping("/broadcast/collect")
public class BroadcastCollectController extends BaseController
{
    @Autowired
    private IBroadcastCollectService broadcastCollectService;

    /**
     * 查询收藏列表
     */
    @PreAuthorize("@ss.hasPermi('broadcast:collect:list')")
    @GetMapping("/list")
    @ChackRoleAnnotation()
    public TableDataInfo list(BroadcastCollectDto broadcastCollectDto)
    {
        startPage();
        List<BroadcastCollectVo> list = broadcastCollectService.selectBroadcastCollectList(broadcastCollectDto);
        return getDataTable(list);
    }

    /**
     * 导出收藏列表
     */
    @PreAuthorize("@ss.hasPermi('broadcast:collect:export')")
    @Log(title = "收藏", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ChackRoleAnnotation()
    public void export(HttpServletResponse response, BroadcastCollectDto broadcastCollectDto)
    {
        List<BroadcastCollectVo> list = broadcastCollectService.selectBroadcastCollectList(broadcastCollectDto);
        ExcelUtil<BroadcastCollectVo> util = new ExcelUtil<BroadcastCollectVo>(BroadcastCollectVo.class);
        util.exportExcel(response, list, "收藏数据");
    }

    /**
     * 获取收藏详细信息
     */
    @PreAuthorize("@ss.hasPermi('broadcast:collect:query')")
    @GetMapping(value = "/{collectId}")
    @ChackRoleAnnotation(1)
    public AjaxResult getInfo(@PathVariable("collectId") Long collectId,Long guildId)
    {
        return success(broadcastCollectService.selectBroadcastUserIdCollectId(collectId,guildId));
    }

    /**
     * 新增收藏
     */
    @PreAuthorize("@ss.hasPermi('broadcast:collect:add')")
    @Log(title = "收藏", businessType = BusinessType.INSERT)
    @PostMapping
    @ChackRoleAnnotation()
    public AjaxResult add(@Validated  @RequestBody BroadcastCollectDto broadcastCollect)
    {
        return toAjax(broadcastCollectService.insertBroadcastCollect(broadcastCollect));
    }

    /**
     * 修改收藏
     */
    @PreAuthorize("@ss.hasPermi('broadcast:collect:edit')")
    @Log(title = "收藏", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody BroadcastCollect broadcastCollect)
    {
        return toAjax(broadcastCollectService.updateBroadcastCollect(broadcastCollect));
    }

    /**
     * 删除收藏
     */
    @PreAuthorize("@ss.hasPermi('broadcast:collect:remove')")
    @Log(title = "收藏", businessType = BusinessType.DELETE)
	@DeleteMapping("/{collectIds}")
    public AjaxResult remove(@PathVariable Long[] collectIds)
    {
        return toAjax(broadcastCollectService.deleteBroadcastCollectByCollectIds(collectIds));
    }
}
