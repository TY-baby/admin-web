package com.feitu.broadcast.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.feitu.broadcast.domain.BroadcastGuild;
import com.feitu.broadcast.domain.vo.BroadcastGuildVo;
import com.feitu.broadcast.domain.vo.GuildHistoryVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 公会
Mapper接口
 *
 * @author LJ
 * @date 2023-10-12
 */
@Mapper
public interface BroadcastGuildMapper extends BaseMapper<BroadcastGuild>
{
    /**
     * 查询公会

     *
     * @param guildId 公会
主键
     * @return 公会

     */
    public BroadcastGuild selectBroadcastGuildByGuildId(Long guildId);

    /**
     * 查询公会
列表
     *
     * @param broadcastGuild 公会

     * @return 公会
集合
     */
    public List<BroadcastGuild> selectBroadcastGuildList(BroadcastGuild broadcastGuild);

    /**
     * 新增公会

     *
     * @param broadcastGuild 公会

     * @return 结果
     */
    public int insertBroadcastGuild(BroadcastGuild broadcastGuild);

    /**
     * 修改公会

     *
     * @param broadcastGuild 公会

     * @return 结果
     */
    public int updateBroadcastGuild(BroadcastGuild broadcastGuild);

    /**
     * 删除公会

     *
     * @param guildId 公会
主键
     * @return 结果
     */
    public int deleteBroadcastGuildByGuildId(Long guildId);

    /**
     * 批量删除公会

     *
     * @param guildIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBroadcastGuildByGuildIds(List<Long> guildIds);

    /**
     * mq 审核报错信息添加
     *
     * @param broadcastGuild
     */
    int MqUpdateBroadcastGuild(BroadcastGuild broadcastGuild);

    /**
     * 公会列表
     */
    public List<BroadcastGuildVo>  findList(@Param("search") String search, @Param("userId") Long userId);

    /***
     *	\* @param legalCard 法人身份证
     *	\* @return com.feitu.broadcast.domain.BroadcastGuild
     *  \* @Date 2023/12/12 10:28
     *  \* @Author Predator
     *  \* @Description
     *  \*  根据法人身份证查询
     **/
    BroadcastGuild selectlegalCard(String legalCard);
    /**
     * 根据手机端用户id查询后端id判断用户是否拥有公会
     *
     * @param userId 用户id
     *               主键
     * @return 结果
     */
    public BroadcastGuild checkbyUserId(Long userId);

    /**
     * 获取公会信息
     */
    public BroadcastGuildVo findGuildInfo(Long guildId);
    Integer guildJob(String notes);

    /**
     * @param guildId 工会id
     * @return java.util.List<com.feitu.broadcast.domain.vo.GuildHistoryVo>
     * @Date 2024/3/1 14:41
     * @Author Predator
     * @Description 查询退出工会操作信息
     **/
    List<GuildHistoryVo> selectExitList(Long guildId);
}
