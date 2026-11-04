package com.feitu.treasurebox.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.feitu.common.core.domain.entity.SysUserInformation;
import com.feitu.treasurebox.domain.Sessionlist;
import com.feitu.treasurebox.domain.SysNocticeVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 会话列表Mapper接口
 *
 * @author feitu
 * @date 2023-12-19
 */
public interface SessionlistMapper extends BaseMapper<Sessionlist> {
    /**
     * 查询会话列表
     *
     * @param id 会话列表主键
     * @return 会话列表
     */
    public Sessionlist selectSessionlistById(Long id);

    /**
     * 查询会话列表列表
     *
     * @param sessionlist 会话列表
     * @return 会话列表集合
     */
    public List<Sessionlist> selectSessionlistList(Sessionlist sessionlist);

    /**
     * 新增会话列表
     *
     * @param sessionlist 会话列表
     * @return 结果
     */
    public int insertSessionlist(Sessionlist sessionlist);

    /**
     * 修改会话列表
     *
     * @param sessionlist 会话列表
     * @return 结果
     */
    public int updateSessionlist(Sessionlist sessionlist);

    /**
     * 删除会话列表
     *
     * @param id 会话列表主键
     * @return 结果
     */
    public int deleteSessionlistById(Long id);

    /**
     * 批量删除会话列表
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSessionlistByIds(Long[] ids);

    /**
     * 查询当期用户所有会话
     *
     * @param userId
     * @return
     */
    List<Sessionlist> getAllSessionList(Long userId);

    /**
     * 查询当期用户好友会话
     *
     * @param userId
     * @return
     */
    List<Sessionlist> getFriendSessionList(@Param("userId") Long userId);

    /**
     * 查询当期用户陌生人会话
     *
     * @param userId
     * @return
     */
    List<Sessionlist> getStrangerSessionList(@Param("userId") Long userId);

    /**
     * 根据发送人id和接收人id查询发送人的会话列表
     *
     * @param userId
     * @param recipientId
     * @return
     */
    Sessionlist selectByUserIdAndRecipientId(Long userId, Long recipientId);

    /**
     * 发送者删除聊天记录
     *
     * @return
     */
    int deRecipientlUser(Sessionlist sessionlist);

    /**
     * 根据接收人id和发送人id查询发送人的会话列表
     *
     * @param recipientId2
     * @param userId2
     * @return
     */
    Sessionlist selectByRecipientIdAndUserId(Long recipientId2, Long userId2);

    /**
     * 查询系统通知最近的一条消息
     *
     * @return
     */
    SysNocticeVO selectNoticeByTime();

    /**
     * 根据会话id查询接送人
     *
     * @param conversationId
     * @return
     */
    Sessionlist selectByConversationId(String conversationId);

    /**
     * 查询当前用户全部消息
     *
     * @param userId
     * @return
     */
    List<Sessionlist> selelctAllByUserId(Long userId);

    /**
     * 根据用户名模糊查询
     *
     * @param nickName
     * @return
     */
    List<SysUserInformation> getUseByNickName(String nickName);
}
