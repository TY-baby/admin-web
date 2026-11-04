package com.feitu.broadcast.service;

import java.util.List;
import com.feitu.broadcast.domain.BroadcastDefBkgd;
import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.common.annotation.Param;
import com.feitu.common.annotation.ParamCheck;
import com.feitu.common.core.domain.AjaxResult;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * 系统默认房间背景图Service接口
 * 
 * @author feitu
 * @date 2023-12-18
 */
public interface IBroadcastDefBkgdService extends IService<BroadcastDefBkgd>
{
    /**
     * 查询系统默认房间背景图
     * 
     * @param defBkgdId 系统默认房间背景图主键
     * @return 系统默认房间背景图
     */
    public BroadcastDefBkgd selectBroadcastDefBkgdByDefBkgdId(Long defBkgdId);

    /**
     * 查询系统默认房间背景图列表
     * 
     * @param broadcastDefBkgd 系统默认房间背景图
     * @return 系统默认房间背景图集合
     */
    public List<BroadcastDefBkgd> selectBroadcastDefBkgdList(BroadcastDefBkgd broadcastDefBkgd);

    /**
     * 新增系统默认房间背景图
     * 
     * @param broadcastDefBkgd 系统默认房间背景图
     * @return 结果
     */
    public int insertBroadcastDefBkgd(BroadcastDefBkgd broadcastDefBkgd);

    /**
     * 修改系统默认房间背景图
     * 
     * @param broadcastDefBkgd 系统默认房间背景图
     * @return 结果
     */
    public int updateBroadcastDefBkgd(BroadcastDefBkgd broadcastDefBkgd);

    /**
     * 批量删除系统默认房间背景图
     * 
     * @param defBkgdIds 需要删除的系统默认房间背景图主键集合
     * @return 结果
     */
    public int deleteBroadcastDefBkgdByDefBkgdIds(Long[] defBkgdIds);

    /**
     * 删除系统默认房间背景图信息
     * 
     * @param defBkgdId 系统默认房间背景图主键
     * @return 结果
     */
    public int deleteBroadcastDefBkgdByDefBkgdId(Long defBkgdId);

    /**
     * 获取系统默认房间背景图详细信息
     */
    public int updateDefBkgd(Long defBkgdId,Long roomId);
    /**
     * 获取一张默认图
     */
    public String getDefOne();
}
