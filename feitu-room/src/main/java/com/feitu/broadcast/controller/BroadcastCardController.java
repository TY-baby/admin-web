package com.feitu.broadcast.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.feitu.broadcast.domain.dto.BroadcastCardDto;
import com.feitu.broadcast.domain.vo.BroadcastCardVo;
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
import com.feitu.broadcast.domain.BroadcastCard;
import com.feitu.broadcast.service.IBroadcastCardService;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

/**
 * 热门卡Controller
 * 
 * @author LJ
 * @date 2023-11-14
 */
@RestController
@RequestMapping("/broadcast/card")
public class BroadcastCardController extends BaseController
{
    @Autowired
    private IBroadcastCardService broadcastCardService;

    /**
     * 查询热门卡列表
     */
    @PreAuthorize("@ss.hasPermi('broadcast:card:list')")
    @GetMapping("/list")
    public TableDataInfo list(BroadcastCardDto broadcastCard)
    {
        startPage();
        List<BroadcastCardVo> list = broadcastCardService.selectBroadcastCardList(broadcastCard);
        return getDataTable(list);
    }

    /**
     * 导出热门卡列表
     */
    @PreAuthorize("@ss.hasPermi('broadcast:card:export')")
    @Log(title = "热门卡", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BroadcastCardDto broadcastCard)
    {
        List<BroadcastCardVo> list = broadcastCardService.selectBroadcastCardList(broadcastCard);
        ExcelUtil<BroadcastCardVo> util = new ExcelUtil<BroadcastCardVo>(BroadcastCardVo.class);
        util.exportExcel(response, list, "热门卡数据");
    }

    /**
     * 获取热门卡详细信息
     */
    @PreAuthorize("@ss.hasPermi('broadcast:card:query')")
    @GetMapping(value = "/{cardId}")
    public AjaxResult getInfo(@PathVariable("cardId") Long cardId)
    {
        return success(broadcastCardService.selectBroadcastCardByCardId(cardId));
    }

    /**
     * 新增热门卡
     */
    @PreAuthorize("@ss.hasPermi('broadcast:card:add')")
    @Log(title = "热门卡", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody @Validated BroadcastCardDto broadcastCard)
    {
        return toAjax(broadcastCardService.insertBroadcastCard(broadcastCard));
    }

    /**
     * 修改热门卡
     */
    @PreAuthorize("@ss.hasPermi('broadcast:card:edit')")
    @Log(title = "热门卡", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BroadcastCardDto broadcastCard)
    {
        return toAjax(broadcastCardService.updateBroadcastCard(broadcastCard));
    }

    /**
     * 删除热门卡
     */
    @PreAuthorize("@ss.hasPermi('broadcast:card:remove')")
    @Log(title = "热门卡", businessType = BusinessType.DELETE)
	@DeleteMapping("/{cardIds}")
    public AjaxResult remove(@PathVariable Long[] cardIds)
    {
        return toAjax(broadcastCardService.deleteBroadcastCardByCardIds(cardIds));
    }


}
