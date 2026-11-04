package com.feitu.broadcast.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.broadcast.domain.BroadcastGuild;
import com.feitu.broadcast.domain.BroadcastRoom;
import com.feitu.broadcast.domain.vo.BroadcastGuildVo;
import com.feitu.broadcast.domain.vo.BroadcastMemberVo;
import com.feitu.broadcast.domain.vo.GuildHistoryVo;
import org.quartz.SchedulerException;

import java.util.List;
import java.util.Map;

/**
 * 公会
 * Service接口
 *
 * @author LJ
 * @date 2023-10-12
 */
public interface IBroadcastGuildService extends IService<BroadcastGuild> {
    /**
     * 查询公会
     *
     * @param guildId 公会主键
     * @return 公会
     */
    public BroadcastGuild selectBroadcastGuildByGuildId(Long guildId);

    /**
     * 查询公会列表
     *
     * @param broadcastGuild 公会
     * @return 公会集合
     */
    public List<BroadcastGuild> selectBroadcastGuildList(BroadcastGuild broadcastGuild);

    /**
     * 新增公会
     *
     * @param broadcastGuild 公会
     * @return 结果
     */
    public Long insertBroadcastGuild(BroadcastGuild broadcastGuild);

    /**
     * 获取公会入驻信息信息
     */
    public BroadcastGuild getRegisterInfo();

    /**
     * 判断公会是否存在，公会是否审核通过
     */
    public Boolean ifExist(Long guildId);

    /**
     * 修改公会
     *
     * @param broadcastGuild 公会
     * @return 结果
     */
    public int updateBroadcastGuild(BroadcastGuild broadcastGuild);

    /**
     * 批量删除公会
     *
     * @param guildIds 需要删除的公会主键集合
     * @return 结果
     */
    public int deleteBroadcastGuildByGuildIds(List<Long> guildIds);

    /**
     * 删除公会信息
     *
     * @param guildId 公会主键
     * @return 结果
     */
    public int deleteBroadcastGuildByGuildId(Long guildId);

    /**
     * 根据用户id查询公会是否存在
     *
     * @param userId 用户id
     *               主键
     * @return 结果
     */
    BroadcastGuild findByUserId(Long userId);

    /**
     * 根据手机端用户id查询后端id判断用户是否拥有公会
     *
     * @param userId 用户id
     *               主键
     * @return 结果
     */
    public BroadcastGuild checkbyUserId(Long userId);

    /**
     * 获取所有公会id
     *
     * @return 结果
     */
    List<Long> guildIdList();

    /**
     * 根据公会id获取公会名，公司名
     *
     * @return 结果
     */
    BroadcastGuild findById(Long guildId);

    /**
     * mq 审核报错信息添加
     *
     * @param broadcastGuild
     */
    boolean MqUpdateBroadcastGuild(BroadcastGuild broadcastGuild);

    /**
     * 公会列表
     */
    public List<BroadcastGuildVo> findList(String search);


    /***
     *  \* @Date 2023/12/12 10:22
     *  \* @Author Predator
     *  \* @Description
     *  \* 后台工会注册身份匹配
     **/
    boolean selectGuildUniqueMatching(BroadcastGuild broadcastGuild);

    /**
     * 获取公会信息
     */
    BroadcastGuildVo findGuildInfo(Long guildId);
   void guildJob();

   /**
    * @param value description
    * @return java.util.List<com.feitu.broadcast.domain.BroadcastGuild>
    * @Date 2024/2/5 18:14
    * @Author Predator
    * @Description app搜索公会
    **/
    List<BroadcastGuild> selectAppList(String value);

    /**
     * @param guildId 工会id
     * @return java.util.List<com.feitu.broadcast.domain.vo.GuildHistoryVo>
     * @Date 2024/3/1 14:41
     * @Author Predator
     * @Description 查询退出工会操作信息
     **/
    List<GuildHistoryVo> selectExitList(Long guildId);


    /**
     * @return com.feitu.common.core.domain.AjaxResult
     * @Date 2024/3/5 10:30
     * @Author Predator
     * @Description 获取公户信息
     **/
    Map<String,Object> guildInfo(Long guildId);

    /**
     * @param broadcastGuild 修改工会内容
     * @return com.feitu.common.core.domain.AjaxResult
     * @Date 2024/3/4 11:53
     * @Author Predator
     * @Description 工会修改工会信息
     **/
    int appUpdate(BroadcastGuild broadcastGuild);

    /**
     * @param userId 用户成员id
     * @param type  1设置管理员 0取消管理员
     * @return com.feitu.common.core.domain.AjaxResult
     * @Date 2024/3/5 11:10
     * @Author Predator
     * @Description 设置工会成员管理
     **/
    int setManage(Long userId,String type);

    /**
     * @param guildId 工会id
     * @param search 搜索条件（昵称或者id）
     * @return com.feitu.common.core.domain.AjaxResult
     * @Date 2024/3/5 17:52
     * @Author Predator
     * @Description 查询工会成员
     **/
    List<BroadcastMemberVo> guildMember(Long guildId, String search);

    /**
     * @param guildId 工会id
     * @param search 搜索条件（昵称或者id）
     * @return com.feitu.common.core.domain.AjaxResult
     * @Date 2024/3/5 17:52
     * @Author Predator
     * @Description 查询工会房间列表
     **/
    List<BroadcastRoom> guildRoom(Long guildId, String search);
}
