package com.feitu.broadcast.service.impl;

import java.util.List;
        import com.feitu.common.utils.DateUtils;
import com.feitu.common.utils.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.feitu.broadcast.mapper.BroadcastDefBkgdMapper;
import com.feitu.broadcast.domain.BroadcastDefBkgd;
import com.feitu.broadcast.service.IBroadcastDefBkgdService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

/**
 * 系统默认房间背景图Service业务层处理
 *
 * @author feitu
 * @date 2023-12-18
 */
@Service
public class BroadcastDefBkgdServiceImpl extends ServiceImpl<BroadcastDefBkgdMapper, BroadcastDefBkgd> implements IBroadcastDefBkgdService {
    @Autowired
    private BroadcastDefBkgdMapper broadcastDefBkgdMapper;

    /**
     * 查询系统默认房间背景图
     *
     * @param defBkgdId 系统默认房间背景图主键
     * @return 系统默认房间背景图
     */
    @Override
    public BroadcastDefBkgd selectBroadcastDefBkgdByDefBkgdId(Long defBkgdId) {
        return broadcastDefBkgdMapper.selectBroadcastDefBkgdByDefBkgdId(defBkgdId);
    }

    /**
     * 查询系统默认房间背景图列表
     *
     * @param broadcastDefBkgd 系统默认房间背景图
     * @return 系统默认房间背景图
     */
    @Override
    public List<BroadcastDefBkgd> selectBroadcastDefBkgdList(BroadcastDefBkgd broadcastDefBkgd) {
        return broadcastDefBkgdMapper.selectBroadcastDefBkgdList(broadcastDefBkgd);
    }

    /**
     * 新增系统默认房间背景图
     *
     * @param broadcastDefBkgd 系统默认房间背景图
     * @return 结果
     */
    @Override
    public int insertBroadcastDefBkgd(BroadcastDefBkgd broadcastDefBkgd) {
         broadcastDefBkgd.setCreateBy(SecurityUtils.getUserId());
            return broadcastDefBkgdMapper.insertBroadcastDefBkgd(broadcastDefBkgd);
    }

    /**
     * 修改系统默认房间背景图
     *
     * @param broadcastDefBkgd 系统默认房间背景图
     * @return 结果
     */
    @Override
    public int updateBroadcastDefBkgd(BroadcastDefBkgd broadcastDefBkgd) {
        return broadcastDefBkgdMapper.updateBroadcastDefBkgd(broadcastDefBkgd);
    }

    /**
     * 批量删除系统默认房间背景图
     *
     * @param defBkgdIds 需要删除的系统默认房间背景图主键
     * @return 结果
     */
    @Override
    public int deleteBroadcastDefBkgdByDefBkgdIds(Long[] defBkgdIds) {
        return broadcastDefBkgdMapper.deleteBroadcastDefBkgdByDefBkgdIds(defBkgdIds);
    }

    /**
     * 删除系统默认房间背景图信息
     *
     * @param defBkgdId 系统默认房间背景图主键
     * @return 结果
     */
    @Override
    public int deleteBroadcastDefBkgdByDefBkgdId(Long defBkgdId) {
        return broadcastDefBkgdMapper.deleteBroadcastDefBkgdByDefBkgdId(defBkgdId);
    }
    /**
     * 获取系统默认房间背景图详细信息
     */
    public int updateDefBkgd(Long defBkgdId,Long roomId) {
        return broadcastDefBkgdMapper.updateDefBkgd(defBkgdId,roomId);
    }
    /**
     * 获取一张默认图
     */
    public String getDefOne(){
        return broadcastDefBkgdMapper.getDefOne();
    };
}
