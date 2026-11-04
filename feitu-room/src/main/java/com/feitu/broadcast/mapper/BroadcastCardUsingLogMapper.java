package com.feitu.broadcast.mapper;

import java.util.List;
import com.feitu.broadcast.domain.BroadcastCardUsingLog;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * 推热门记录（卡片使用记录）Mapper接口
 * 
 * @author LJ
 * @date 2023-11-19
 */
public interface BroadcastCardUsingLogMapper extends BaseMapper<BroadcastCardUsingLog>
{
    /**
     * 查询推热门记录（卡片使用记录）
     * 
     * @param cardUsingId 推热门记录（卡片使用记录）主键
     * @return 推热门记录（卡片使用记录）
     */
    public BroadcastCardUsingLog selectBroadcastCardUsingLogByCardUsingId(Long cardUsingId);

    /**
     * 查询推热门记录（卡片使用记录）列表
     * 
     * @param broadcastCardUsingLog 推热门记录（卡片使用记录）
     * @return 推热门记录（卡片使用记录）集合
     */
    public List<BroadcastCardUsingLog> selectBroadcastCardUsingLogList(BroadcastCardUsingLog broadcastCardUsingLog);

    /**
     * 新增推热门记录（卡片使用记录）
     * 
     * @param broadcastCardUsingLog 推热门记录（卡片使用记录）
     * @return 结果
     */
    public int insertBroadcastCardUsingLog(BroadcastCardUsingLog broadcastCardUsingLog);

    /**
     * 修改推热门记录（卡片使用记录）
     * 
     * @param broadcastCardUsingLog 推热门记录（卡片使用记录）
     * @return 结果
     */
    public int updateBroadcastCardUsingLog(BroadcastCardUsingLog broadcastCardUsingLog);

    /**
     * 删除推热门记录（卡片使用记录）
     * 
     * @param cardUsingId 推热门记录（卡片使用记录）主键
     * @return 结果
     */
    public int deleteBroadcastCardUsingLogByCardUsingId(Long cardUsingId);

    /**
     * 批量删除推热门记录（卡片使用记录）
     * 
     * @param cardUsingIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBroadcastCardUsingLogByCardUsingIds(Long[] cardUsingIds);

//    /**
//     * @Date 2024/3/9 15:04
//     * @Author Predator
//     * @Description
//     **/
//    List<BroadcastCardUsingLog> getUseList();
}
