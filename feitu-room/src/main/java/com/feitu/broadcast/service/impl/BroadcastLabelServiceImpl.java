package com.feitu.broadcast.service.impl;

import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.feitu.broadcast.domain.BroadcastRoom;
import com.feitu.broadcast.domain.vo.BroadcastLabelVo;
import com.feitu.broadcast.service.IBroadcastRoomService;
import com.feitu.common.utils.bean.MyBeanUtils;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.common.utils.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.feitu.broadcast.mapper.BroadcastLabelMapper;
import com.feitu.broadcast.domain.BroadcastLabel;
import com.feitu.broadcast.service.IBroadcastLabelService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

/**
 * 标签Service业务层处理
 *
 * @author feitu
 * @date 2023-10-19
 */
@Service
public class BroadcastLabelServiceImpl extends ServiceImpl<BroadcastLabelMapper, BroadcastLabel> implements IBroadcastLabelService {
    @Autowired
    private BroadcastLabelMapper broadcastLabelMapper;
    @Autowired
    private IBroadcastRoomService broadcastRoomService;

    /**
     * 查询标签
     *
     * @param labelId 标签主键
     * @return 标签
     */
    @Override
    public BroadcastLabel selectBroadcastLabelByLabelId(Long labelId) {
        return broadcastLabelMapper.selectById(labelId);
    }

    /**
     * 查询标签列表
     *
     * @param broadcastLabel 标签
     * @return 标签
     */
    @Override
    public List<BroadcastLabel> selectBroadcastLabelList(BroadcastLabel broadcastLabel) {
        LambdaQueryWrapper<BroadcastLabel> lambd = new LambdaQueryWrapper<>();
        lambd.like(!StringUtils.isEmpty(broadcastLabel.getLabelName()), BroadcastLabel::getLabelName, broadcastLabel.getLabelName())
                .eq(!StringUtils.isEmpty(broadcastLabel.getLabelStatus()), BroadcastLabel::getLabelStatus, broadcastLabel.getLabelStatus())
                .eq(!StringUtils.isEmpty(broadcastLabel.getLabelType()), BroadcastLabel::getLabelType, broadcastLabel.getLabelType());
        List<BroadcastLabel> list = broadcastLabelMapper.selectList(lambd);
        BroadcastRoom one = broadcastRoomService.getOne(
                new LambdaQueryWrapper<BroadcastRoom>()
                        .eq(BroadcastRoom::getRoomType, broadcastLabel.getLabelType())
                        .eq(BroadcastRoom::getOccupantId, SecurityUtils.getUserId())
        );
        if (one!=null)list.stream().forEach(l->l.setDefaultLabelId(one.getLabelId()));
        return list;
    }

    /**
     * 新增标签
     *
     * @param broadcastLabel 标签
     * @return 结果
     */
    @Override
    public int insertBroadcastLabel(BroadcastLabel broadcastLabel) {
        broadcastLabel.setCreateBy(SecurityUtils.getUserId());
        return broadcastLabelMapper.insert(broadcastLabel);
    }

    /**
     * 修改标签
     *
     * @param broadcastLabel 标签
     * @return 结果
     */
    @Override
    public int updateBroadcastLabel(BroadcastLabel broadcastLabel) {
        broadcastLabel.setUpdateBy(SecurityUtils.getUserId());
        return broadcastLabelMapper.updateById(broadcastLabel);
    }

    /**
     * 通过标签获取房间列表
     */
    @Override
    public BroadcastLabel findLabelByRoom(Long labelId) {
        return broadcastLabelMapper.findLabelByRoom(labelId);
    }

    /**
     * 批量删除标签
     *
     * @param labelIds 需要删除的标签主键
     * @return 结果
     */
    @Override
    public int deleteBroadcastLabelByLabelIds(List<Long> labelIds) {
        return broadcastLabelMapper.deleteBatchIds(labelIds);
    }

    /**
     * 删除标签信息
     *
     * @param labelId 标签主键
     * @return 结果
     */
    @Override
    public int deleteBroadcastLabelByLabelId(Long labelId) {
        return broadcastLabelMapper.deleteById(labelId);
    }
}
