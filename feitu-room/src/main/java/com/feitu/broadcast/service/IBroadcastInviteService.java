package com.feitu.broadcast.service;

import java.util.List;
import java.util.Map;

import com.feitu.broadcast.domain.BroadcastInvite;
import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.page.TableDataInfo;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * 主播邀约记录Service接口
 * 
 * @author LJ
 * @date 2023-11-11
 */
public interface IBroadcastInviteService extends IService<BroadcastInvite>
{
    /**
     * 查询主播邀约记录
     * 
     * @param inviteId 主播邀约记录主键
     * @return 主播邀约记录
     */
    public BroadcastInvite selectBroadcastInviteByInviteId(Long inviteId ,Long guildId);

    /**
     * 查询主播邀约记录列表
     * 
     * @param broadcastInvite 主播邀约记录
     * @return 主播邀约记录集合
     */
    public List<BroadcastInvite> selectBroadcastInviteList(BroadcastInvite broadcastInvite);

    /**
     * 新增主播邀约记录
     * 
     * @param broadcastInvite 主播邀约记录
     * @return 结果
     */
    public Map<String,Object> insertBroadcastInvite(BroadcastInvite broadcastInvite);

    /**
     * 修改主播邀约记录
     * 
     * @param broadcastInvite 主播邀约记录
     * @return 结果
     */
    public int updateBroadcastInvite(BroadcastInvite broadcastInvite);

    /**
     * 批量删除主播邀约记录
     * 
     * @param inviteIds 需要删除的主播邀约记录主键集合
     * @return 结果
     */
    public int deleteBroadcastInviteByInviteIds(Long[] inviteIds,Long guildId);

    /**
     * 删除主播邀约记录信息
     * 
     * @param inviteId 主播邀约记录主键
     * @return 结果
     */
    public int deleteBroadcastInviteByInviteId(Long inviteId);
    /**
     *
     * 主播确认邀请
     */
    public int ackInviteStatus(BroadcastInvite broadcastInvite);
    /**
     * 查看邀约主播的公会列表
     */
    public List<BroadcastInvite> findByUserId(BroadcastInvite broadcastInvite);
    /**
     * 同意（拒绝）加入
     */
    public int decision(BroadcastInvite broadcastInvite);
    /**
     * 申请公会
     */
    public  Map<String, Object> applyGuild(Long guildId);
    /**
     * 同意（拒绝）申请
     */
    public int examineApply(BroadcastInvite broadcastInvite);

}
