package com.feitu.broadcast.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.feitu.broadcast.annotation.ChackRoleAnnotation;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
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
import com.feitu.broadcast.domain.BroadcastGuildCard;
import com.feitu.broadcast.service.IBroadcastGuildCardService;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

/**
 * 公会热门卡关联Controller
 * 
 * @author feitu
 * @date 2023-11-16
 */
@RestController
@RequestMapping("/broadcast/guildCard")
public class BroadcastGuildCardController extends BaseController
{
    @Autowired
    private IBroadcastGuildCardService broadcastGuildCardService;

    /**
     * 查询公会热门卡关联列表
     */
    @PreAuthorize("@ss.hasPermi('broadcast:guildCard:list')")
    @GetMapping("/list")
    @ChackRoleAnnotation
    public TableDataInfo list(BroadcastGuildCard broadcastGuildCard)
    {
        startPage();
        List<BroadcastGuildCard> list = broadcastGuildCardService.selectBroadcastGuildCardList(broadcastGuildCard);
        return getDataTable(list);
    }

    /**
     * 导出公会热门卡关联列表
     */
    @PreAuthorize("@ss.hasPermi('broadcast:guildCard:export')")
    @Log(title = "公会热门卡关联", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BroadcastGuildCard broadcastGuildCard)
    {
        List<BroadcastGuildCard> list = broadcastGuildCardService.selectBroadcastGuildCardList(broadcastGuildCard);
        ExcelUtil<BroadcastGuildCard> util = new ExcelUtil<BroadcastGuildCard>(BroadcastGuildCard.class);
        util.exportExcel(response, list, "公会热门卡关联数据");
    }

    /**
     * 获取公会热门卡关联详细信息
     */
    @PreAuthorize("@ss.hasPermi('broadcast:guildCard:query')")
    @GetMapping(value = "/{guildCardId}")
    public AjaxResult getInfo(@PathVariable("guildCardId") Long guildCardId)
    {
        return success(broadcastGuildCardService.selectBroadcastGuildCardByGuildCardId(guildCardId));
    }

    /**
     * 新增公会热门卡关联
     */
    @PreAuthorize("@ss.hasPermi('broadcast:guildCard:add')")
    @Log(title = "公会热门卡关联", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BroadcastGuildCard broadcastGuildCard)
    {
        return toAjax(broadcastGuildCardService.insertBroadcastGuildCard(broadcastGuildCard));
    }

    /**
     * 修改公会热门卡关联
     */
    @PreAuthorize("@ss.hasPermi('broadcast:guildCard:edit')")
    @Log(title = "公会热门卡关联", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BroadcastGuildCard broadcastGuildCard)
    {
        return toAjax(broadcastGuildCardService.updateBroadcastGuildCard(broadcastGuildCard));
    }

    /**
     * 删除公会热门卡关联
     */
    @PreAuthorize("@ss.hasPermi('broadcast:guildCard:remove')")
    @Log(title = "公会热门卡关联", businessType = BusinessType.DELETE)
	@DeleteMapping("/{guildCardIds}")
    public AjaxResult remove(@PathVariable Long[] guildCardIds)
    {
        return toAjax(broadcastGuildCardService.deleteBroadcastGuildCardByGuildCardIds(guildCardIds));
    }
    /**
     * 根据公会id获取卡片列表
     */
    @GetMapping("/getCardInfo/{guildId}")
    public TableDataInfo getCardInfo(@PathVariable Long guildId){
        return getDataTable(broadcastGuildCardService.getCardInfo(guildId));
    }
}
