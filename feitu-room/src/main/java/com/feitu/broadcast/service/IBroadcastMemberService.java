package com.feitu.broadcast.service;

import java.util.List;
import com.feitu.broadcast.domain.BroadcastMember;
import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.common.annotation.Log;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.enums.BusinessType;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * 公会成员Service接口
 * 
 * @author LJ
 * @date 2023-10-14
 */
public interface IBroadcastMemberService extends IService<BroadcastMember>
{
    /**
     * 查询公会成员
     * 
     * @param memberId 公会成员主键
     * @return 公会成员
     */
    public BroadcastMember selectBroadcastMemberByMemberId(Long memberId,Long guildId);
    /**
     * 获取房间所有成员信息
     */
    public List<BroadcastMember> getRoomInfo(@RequestBody BroadcastMember broadcastMember);
    /**
     * 查询公会成员列表
     * 
     * @param broadcastMember 公会成员
     * @return 公会成员集合
     */
    public List<BroadcastMember> selectBroadcastMemberList(BroadcastMember broadcastMember);

    /**
     * 新增公会成员
     * 
     * @param broadcastMember 公会成员
     * @return 结果
     */
    public int insertBroadcastMember(BroadcastMember broadcastMember);

    /**
     * 修改公会成员
     * 
     * @param broadcastMember 公会成员
     * @return 结果
     */
    public int updateBroadcastMember(BroadcastMember broadcastMember);
    /**
     * 根据公会族长id查看公会所有成员
     *
     * @param userId 公会成员
     * @return 结果
     */
    List<BroadcastMember> findByUserId(Long userId);
    /**
     * 判断用户是否加入公会
     *
     * @param userId 公会成员
     * @return 结果
     */
    BroadcastMember checkByUserId(Long userId);
    /**
     *根据公会id查看公会所有成员
     *
     */

    public List<BroadcastMember> findByGuildId(Long guildId);

    /**
     * 批量删除公会成员
     * 
     * @param memberIds 需要删除的公会成员主键集合
     * @return 结果
     */
    public int deleteBroadcastMemberByMemberIds(List<Long> memberIds,Long guildId);
    /**
     * 取消房间绑定
     */
    public int cancel(Long memberId,Long guildId);

    /**
     * 删除公会成员信息
     * 
     * @param memberId 公会成员主键
     * @return 结果
     */
    public int deleteBroadcastMemberByMemberId(Long memberId);

    /**
     * 判断用户是否是公会成员
     *
     * @param userId 公会成员主键
     * @return 结果
     */
    public BroadcastMember  judgeByUserId(Long userId);


}
