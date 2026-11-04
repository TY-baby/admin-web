package com.feitu.broadcast.service;

import java.util.List;
import com.feitu.broadcast.domain.BroadcastBlacklist;
import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.broadcast.domain.vo.BroadcastBlacklistVo;
import com.feitu.common.core.domain.AjaxResult;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * 房间黑名单Service接口
 * 
 * @author LJ
 * @date 2023-12-26
 */
public interface IBroadcastBlacklistService extends IService<BroadcastBlacklist>
{
    /**
     * 查询房间黑名单
     * 
     * @param blacklistId 房间黑名单主键
     * @return 房间黑名单
     */
    public BroadcastBlacklist selectBroadcastBlacklistByBlacklistId(Long blacklistId);

    /**
     * 查询房间黑名单列表
     * 
     * @param broadcastBlacklist 房间黑名单
     * @return 房间黑名单集合
     */
    public List<BroadcastBlacklist> selectBroadcastBlacklistList(BroadcastBlacklist broadcastBlacklist);
    /**
     * 查询房间黑名单列表
     */
    public  List<BroadcastBlacklistVo>  blacklistList(BroadcastBlacklist broadcastBlacklist);
    /**
     * 新增房间黑名单
     * 
     * @param broadcastBlacklist 房间黑名单
     * @return 结果
     */
    public int insertBroadcastBlacklist(BroadcastBlacklist broadcastBlacklist);

    /**
     * 修改房间黑名单
     * 
     * @param broadcastBlacklist 房间黑名单
     * @return 结果
     */
    public int updateBroadcastBlacklist(BroadcastBlacklist broadcastBlacklist);

    /**
     * 批量删除房间黑名单
     * 
     * @param blacklistIds 需要删除的房间黑名单主键集合
     * @return 结果
     */
    public int deleteBroadcastBlacklistByBlacklistIds(Long[] blacklistIds);

    /**
     * 删除房间黑名单信息
     *
     * @param blacklistId 房间黑名单主键
     * @return 结果
     */
    public int deleteBroadcastBlacklistByBlacklistId(Long blacklistId);

    /**
     * 查看用户是否被当前房间拉黑
     */
    public BroadcastBlacklist checkUserInRoom( Long roomId, Long userId);

}
