package com.feitu.broadcast.mapper;

import java.util.List;

import com.feitu.broadcast.domain.BroadcastMember;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.feitu.broadcast.domain.es.BroadcastAnchorEs;
import com.feitu.broadcast.domain.vo.BroadcastMemberVo;
import org.apache.ibatis.annotations.Param;

/**
 * 公会成员Mapper接口
 *
 * @author LJ
 * @date 2023-10-14
 */
public interface BroadcastMemberMapper extends BaseMapper<BroadcastMember> {
    /**
     * 查询公会成员
     *
     * @param memberId 公会成员主键
     * @return 公会成员
     */
    public BroadcastMember selectBroadcastMemberByMemberId(Long memberId, Long guildId);

    /**
     * 获取房间所有成员信息
     */
    public List<BroadcastMember> getRoomInfo(BroadcastMember broadcastMember);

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
     * 根据公会id查看公会所有成员
     */
    List<BroadcastMember> findByGuildId(Long findByGuildId);

    /**
     * 取消房间绑定
     */
    public int cancel(@Param("memberId") Long memberId, @Param("guildId") Long guildId);

    /**
     * 删除公会成员
     *
     * @param memberId 公会成员主键
     * @return 结果
     */
    public int deleteBroadcastMemberByMemberId(Long memberId);

    /**
     * 批量删除公会成员
     *
     * @param memberIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBroadcastMemberByMemberIds(@Param("memberIds") Long[] memberIds, @Param("guildId") Long guildId);

    /**
     * 获取所有主播
     */
    public List<BroadcastAnchorEs> findByUserInfo(@Param("search") String search, @Param("userId") Long userId);

    /**
     * @param guildId 工会id
     * @param search 查询条件
     * @return java.util.List<com.feitu.broadcast.domain.BroadcastMember>
     * @Date 2024/3/5 13:33
     * @Author Predator
     * @Description 查询成员信息
     **/
    List<BroadcastMemberVo> selectMembers(@Param("guildId") Long guildId, @Param("search") String search);

    /**
     * @param guildId 用户id
     * @return boolean
     * @Date 2024/3/5 16:37
     * @Author Predator
     * @Description 判断用户工会管理是否达到上限 true没达到 ，false 达到
     **/
    boolean checkManage(Long guildId);
}
