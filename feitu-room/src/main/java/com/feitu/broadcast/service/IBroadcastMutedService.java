package com.feitu.broadcast.service;

import java.util.List;
import com.feitu.broadcast.domain.BroadcastMuted;
import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.broadcast.domain.vo.BroadcastMutedVo;
import com.feitu.common.core.domain.AjaxResult;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * 禁言记录Service接口
 * 
 * @author LJ
 * @date 2023-12-26
 */
public interface IBroadcastMutedService extends IService<BroadcastMuted>
{
    /**
     * 查询禁言记录
     * 
     * @param mutedId 禁言记录主键
     * @return 禁言记录
     */
    public BroadcastMuted selectBroadcastMutedByMutedId(Long mutedId);

    /**
     * 查询禁言记录列表
     * 
     * @param broadcastMuted 禁言记录
     * @return 禁言记录集合
     */
    public List<BroadcastMuted> selectBroadcastMutedList(BroadcastMuted broadcastMuted);



    /**
     * 查询禁言记录列表
     *
     * @param broadcastMuted 禁言记录
     * @return 禁言记录集合
     */
    public List<BroadcastMutedVo> mutedList(BroadcastMuted broadcastMuted);


    /**
     * 新增禁言记录
     * 
     * @param broadcastMuted 禁言记录
     * @return 结果
     */
    public int insertBroadcastMuted(BroadcastMuted broadcastMuted);

    /**
     * 修改禁言记录
     * 
     * @param broadcastMuted 禁言记录
     * @return 结果
     */
    public int updateBroadcastMuted(BroadcastMuted broadcastMuted);

    /**
     * 批量删除禁言记录
     * 
     * @param mutedIds 需要删除的禁言记录主键集合
     * @return 结果
     */
    public int deleteBroadcastMutedByMutedIds(Long[] mutedIds);

    /**
     * 删除禁言记录信息
     * 
     * @param mutedId 禁言记录主键
     * @return 结果
     */
    public int deleteBroadcastMutedByMutedId(Long mutedId);

    /**
     * 操作禁言
     */
    public Integer operation(BroadcastMuted broadcastMuted);
    /**
     * 根据用户id查看是否被禁言
     */
    public BroadcastMuted chackByUserId(BroadcastMuted broadcastMuted);

    /**
     * 根据开播清除禁言表
     * @return
     */
    public int clearByDebutLogId(Long debutLogId);
}
