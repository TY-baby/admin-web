package com.feitu.app.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.app.domain.BroadcastGuildExit;
import com.feitu.app.domain.dto.BroadcastGuildExitDto;
import com.feitu.common.core.page.TableDataInfo;

import java.util.List;

/**
 * 退出工会审核Service接口
 *
 * @author feitu
 * @date 2024-01-20
 */
public interface IBroadcastGuildExitService extends IService<BroadcastGuildExit> {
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
    public TableDataInfo selectBroadcastGuildExitList(BroadcastGuildExit broadcastGuildExit);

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
     * 批量删除退出工会审核
     *
     * @param ids 需要删除的退出工会审核主键集合
     * @return 结果
     */
    public int deleteBroadcastGuildExitByIds(Long[] ids,String status);

    /**
     * 删除退出工会审核信息
     *
     * @param id 退出工会审核主键
     * @return 结果
     */
    public int deleteBroadcastGuildExitById(Long id);

    /**
     * @param userReason 退出公会原因参数
     * @Date 2024/1/20 18:08
     * @Author Predator
     * @Description 退出工会
     **/
    int exitGuild(String userReason);

    /**
     * @return com.feitu.common.core.domain.AjaxResult
     * @Date 2024/2/3 15:00
     * @Author Predator
     * @Description 强制退出工会
     **/
    boolean forceExit();

    /**
     * @Date 2024/2/6 11:26
     * @Author Predator
     * @Description 查询用户退出工会结果
     **/
    BroadcastGuildExit selectExitGuild();

    /**
     * @param guildId 工会id
     * @return java.util.List<com.feitu.app.domain.dto.BroadcastGuildExitDto>
     * @Date 2024/3/1 10:54
     * @Author Predator
     * @Description 查询退出申请列表
     **/
    List<BroadcastGuildExitDto> selectList(Long guildId);

    /**
     * @param id id
     * @param status 1通过  2拒绝
     * @return com.feitu.common.core.domain.AjaxResult
     * @Date 2024/3/1 13:41
     * @Author Predator
     * @Description app用户审核退出工会操作
     **/
    int examineExit(String id, String status);
}
