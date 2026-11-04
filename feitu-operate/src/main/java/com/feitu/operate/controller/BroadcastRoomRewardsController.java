package com.feitu.operate.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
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
import com.feitu.operate.domain.BroadcastRoomRewards;
import com.feitu.operate.service.IBroadcastRoomRewardsService;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

/**
 * broadcast_room_rewardsController
 * 
 * @author feitu
 * @date 2023-12-14
 */
@RestController
@RequestMapping("/operate/rewards")
public class BroadcastRoomRewardsController extends BaseController
{
    @Autowired
    private IBroadcastRoomRewardsService broadcastRoomRewardsService;

    /**
     * 查询broadcast_room_rewards列表
     */
    @PreAuthorize("@ss.hasPermi('operate:rewards:list')")
    @GetMapping("/list")
    public TableDataInfo list(BroadcastRoomRewards broadcastRoomRewards)
    {
        startPage();
        List<BroadcastRoomRewards> list = broadcastRoomRewardsService.selectBroadcastRoomRewardsList(broadcastRoomRewards);
        return getDataTable(list);
    }

    /**
     * 导出broadcast_room_rewards列表
     */
    @PreAuthorize("@ss.hasPermi('operate:rewards:export')")
    @Log(title = "broadcast_room_rewards", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BroadcastRoomRewards broadcastRoomRewards)
    {
        List<BroadcastRoomRewards> list = broadcastRoomRewardsService.selectBroadcastRoomRewardsList(broadcastRoomRewards);
        ExcelUtil<BroadcastRoomRewards> util = new ExcelUtil<BroadcastRoomRewards>(BroadcastRoomRewards.class);
        util.exportExcel(response, list, "broadcast_room_rewards数据");
    }

    /**
     * 获取broadcast_room_rewards详细信息
     */
    @PreAuthorize("@ss.hasPermi('operate:rewards:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(broadcastRoomRewardsService.selectBroadcastRoomRewardsById(id));
    }

    /**
     * 新增broadcast_room_rewards
     */
    @PreAuthorize("@ss.hasPermi('operate:rewards:add')")
    @Log(title = "broadcast_room_rewards", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BroadcastRoomRewards broadcastRoomRewards)
    {
        return toAjax(broadcastRoomRewardsService.insertBroadcastRoomRewards(broadcastRoomRewards));
    }

    /**
     * 修改broadcast_room_rewards
     */
    @PreAuthorize("@ss.hasPermi('operate:rewards:edit')")
    @Log(title = "broadcast_room_rewards", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BroadcastRoomRewards broadcastRoomRewards)
    {
        return toAjax(broadcastRoomRewardsService.updateBroadcastRoomRewards(broadcastRoomRewards));
    }

    /**
     * 删除broadcast_room_rewards
     */
    @PreAuthorize("@ss.hasPermi('operate:rewards:remove')")
    @Log(title = "broadcast_room_rewards", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(broadcastRoomRewardsService.deleteBroadcastRoomRewardsByIds(ids));
    }
}
