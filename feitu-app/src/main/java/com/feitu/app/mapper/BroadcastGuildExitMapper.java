package com.feitu.app.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.feitu.app.domain.BroadcastGuildExit;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 退出工会审核Mapper接口
 *
 * @author feitu
 * @date 2024-01-20
 */
public interface BroadcastGuildExitMapper extends BaseMapper<BroadcastGuildExit> {
    /**
     * 查询退出工会审核
     *
     * @param id 退出工会审核主键
     * @return 退出工会审核
     */
    public BroadcastGuildExit selectBroadcastGuildExitById(Long id);

    /**
     * 查询退出工会审核列表
     *
     * @param broadcastGuildExit 退出工会审核
     * @return 退出工会审核集合
     */
    public List<BroadcastGuildExit> selectBroadcastGuildExitList(BroadcastGuildExit broadcastGuildExit);

    /**
     * 新增退出工会审核
     *
     * @param broadcastGuildExit 退出工会审核
     * @return 结果
     */
    public int insertBroadcastGuildExit(BroadcastGuildExit broadcastGuildExit);

    /**
     * 修改退出工会审核
     *
     * @param broadcastGuildExit 退出工会审核
     * @return 结果
     */
    public int updateBroadcastGuildExit(BroadcastGuildExit broadcastGuildExit);

    /**
     * 删除退出工会审核
     *
     * @param id 退出工会审核主键
     * @return 结果
     */
    public int deleteBroadcastGuildExitById(Long id);

    /**
     * 批量删除退出工会审核
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBroadcastGuildExitByIds(Long[] ids);

    /**
     * @param userId 用户id
     * @param guildId 工会id
     * @return java.util.List<com.feitu.app.domain.BroadcastGuildExit>
     * @Date 2024/2/3 16:23
     * @Author Predator
     * @Description 查询用户被拒绝退出工会记录
     **/
    public List<BroadcastGuildExit> forceExitRecord(@Param("userId") Long userId,
                                              @Param("guildId") Long guildId);

    /**
     * @param userId 用户id
     * @return int
     * @Date 2024/2/15 17:45
     * @Author Predator
     * @Description app废弃之前的记录
     **/
    int discard(Long userId);
}
