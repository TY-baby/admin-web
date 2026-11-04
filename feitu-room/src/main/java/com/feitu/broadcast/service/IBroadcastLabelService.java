package com.feitu.broadcast.service;

import java.util.List;
import com.feitu.broadcast.domain.BroadcastLabel;
import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.broadcast.domain.vo.BroadcastLabelVo;

/**
 * 标签Service接口
 * 
 * @author feitu
 * @date 2023-10-19
 */
public interface IBroadcastLabelService extends IService<BroadcastLabel>
{
    /**
     * 查询标签
     * 
     * @param labelId 标签主键
     * @return 标签
     */
    public BroadcastLabel selectBroadcastLabelByLabelId(Long labelId);

    /**
     * 查询标签列表
     * 
     * @param broadcastLabel 标签
     * @return 标签集合
     */
    public List<BroadcastLabel> selectBroadcastLabelList(BroadcastLabel broadcastLabel);

    /**
     * 新增标签
     * 
     * @param broadcastLabel 标签
     * @return 结果
     */
    public int insertBroadcastLabel(BroadcastLabel broadcastLabel);

    /**
     * 修改标签
     * 
     * @param broadcastLabel 标签
     * @return 结果
     */
    public int updateBroadcastLabel(BroadcastLabel broadcastLabel);
    /**
     * 通过标签获取房间列表
     */
    public   BroadcastLabel findLabelByRoom(Long labelId);

    /**
     * 批量删除标签
     * 
     * @param labelIds 需要删除的标签主键集合
     * @return 结果
     */
    public int deleteBroadcastLabelByLabelIds(List<Long>  labelIds);

    /**
     * 删除标签信息
     * 
     * @param labelId 标签主键
     * @return 结果
     */
    public int deleteBroadcastLabelByLabelId(Long labelId);
}
