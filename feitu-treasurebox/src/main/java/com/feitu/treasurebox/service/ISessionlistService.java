package com.feitu.treasurebox.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.treasurebox.domain.RecipientVO;
import com.feitu.treasurebox.domain.SessionListDTO;
import com.feitu.treasurebox.domain.Sessionlist;

import java.util.List;

/**
 * 会话列表Service接口
 *
 * @author feitu
 * @date 2023-12-19
 */
public interface ISessionlistService extends IService<Sessionlist> {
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
     * 批量删除会话列表
     *
     * @param ids 需要删除的会话列表主键集合
     * @return 结果
     */
    public int deleteSessionlistByIds(Long[] ids);

    /**
     * 删除会话列表信息
     *
     * @param id 会话列表主键
     * @return 结果
     */
    public int deleteSessionlistById(Long id);

    /**
     * 查询当期用户所有会话
     *
     * @param userId
     * @return
     */
    List<RecipientVO> getAllSessionList(Long userId);

    /**
     * 查看系统消息
     *
     * @param userId 发送人Id
     * @return 会话框
     */
    List<RecipientVO> getSysSessionList(Long userId);

    /**
     * 查看好友消息
     *
     * @param userId 发送人Id
     * @return 会话框
     */

    List<RecipientVO> getFriendSessionList(Long userId);

    /**
     * 查看陌生人消息
     *
     * @param userId 发送人Id
     * @return 会话框
     */

    List<RecipientVO> getStrangerSessionList(Long userId);

    /**
     * 发送者删除聊天记录
     *
     * @return
     */
    int deRecipientlUser(String conversationId);

    /**
     * 发送消息保存至会话列表
     *
     * @param dto:conversationId：会话id userId：发送人id
     *                                recipientId：接收人id
     *                                message：消息
     *                                type：类型：0礼物，1图片，2文本
     * @return
     */
    RecipientVO saveInSessionList(SessionListDTO dto);

    /**
     * 清除未读计数器
     *
     * @return
     */
    int clearUnreadMessageCount(String conversationId);

    /**
     * 删除全部
     *
     * @param userId
     * @return
     */
    int clearAllMessage(String userId);

    /**
     * 根据用户名模糊查询
     *
     * @param nickName
     * @return
     */
    List<RecipientVO> getUserByNickName(String nickName);

    /**
     * 全部已读
     *
     * @param userId 用户id
     * @return 是否成功
     */
    boolean readAll(Long userId);
}
