package com.feitu.broadcast.mapper;

import java.util.List;
import com.feitu.broadcast.domain.BroadcastInvite;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

/**
 * 主播邀约记录Mapper接口
 * 
 * @author feitu
 * @date 2023-11-11
 */
public interface BroadcastInviteMapper extends BaseMapper<BroadcastInvite>
{
    /**
     * 查询主播邀约记录
     * 
     * @param inviteId 主播邀约记录主键
     * @return 主播邀约记录
     */
    public BroadcastInvite selectBroadcastInviteByInviteId(@Param("inviteId") Long inviteId, @Param("guildId")Long guildId);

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
    public int insertBroadcastInvite(BroadcastInvite broadcastInvite);

    /**
     * 修改主播邀约记录
     * 
     * @param broadcastInvite 主播邀约记录
     * @return 结果
     */
    public int updateBroadcastInvite(BroadcastInvite broadcastInvite);

    /**
     * 删除主播邀约记录
     * 
     * @param inviteId 主播邀约记录主键
     * @return 结果
     */
    public int deleteBroadcastInviteByInviteId(Long inviteId);

    /**
     * 批量删除主播邀约记录
     * 
     * @param inviteIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBroadcastInviteByInviteIds(Long[] inviteIds,Long guildId);

    /**
     * 写入日志表
     *
     * @param broadcastInvite 需要删除的数据主键集合
     * @return 结果
     */
    public int insertLog(BroadcastInvite broadcastInvite);
    //将其他邀请写入日志
    public int insertLogByUserId(@Param("userId") Long userId,@Param("mess") String mess,@Param("inviteId")Long InviteId);

    //删除用户相关的申请表
    public int  deleteUserId(Long userId);
    //验证用户是否加入公会/已申请加入
    public int checkInfo(@Param("guildId") Long guildId,@Param("userId")Long userId);
    /**
     * 查看邀约主播的公会列表
     */

    public List<BroadcastInvite> findByUserId(BroadcastInvite broadcastInvite);
}
