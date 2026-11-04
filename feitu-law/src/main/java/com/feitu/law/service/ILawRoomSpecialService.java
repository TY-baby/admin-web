package com.feitu.law.service;

import java.util.List;
import com.feitu.law.domain.LawRoomSpecial;
import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.law.domain.LawSpecial;

/**
 * 个人，大厅靓号中间Service接口
 * 
 * @author LJ
 * @date 2023-12-02
 */
public interface ILawRoomSpecialService extends IService<LawRoomSpecial>
{
    /**
     * 查询个人，大厅靓号中间
     *
     * @param specialRoomId 个人，大厅靓号中间主键
     * @return 个人，大厅靓号中间
     */
    public LawRoomSpecial selectBroadcastRoomSpecialBySpecialRoomId(Long specialRoomId);

    /**
     * 查询个人，大厅靓号中间列表
     *
     * @param lawRoomSpecial 个人，大厅靓号中间
     * @return 个人，大厅靓号中间集合
     */
    public List<LawRoomSpecial> selectBroadcastRoomSpecialList(LawRoomSpecial lawRoomSpecial);

    /**
     * 新增个人，大厅靓号中间
     *
     * @param lawRoomSpecial 个人，大厅靓号中间
     * @return 结果
     */
    public int insertBroadcastRoomSpecial(LawRoomSpecial lawRoomSpecial);

    /**
     * 修改个人，大厅靓号中间
     *
     * @param lawRoomSpecial 个人，大厅靓号中间
     * @return 结果
     */
    public int updateBroadcastRoomSpecial(LawRoomSpecial lawRoomSpecial);

    /**
     * 批量删除个人，大厅靓号中间
     *
     * @param specialRoomIds 需要删除的个人，大厅靓号中间主键集合
     * @return 结果
     */
    public int deleteBroadcastRoomSpecialBySpecialRoomIds(Long[] specialRoomIds);

    /**
     * 删除个人，大厅靓号中间信息
     *
     * @param specialRoomId 个人，大厅靓号中间主键
     * @return 结果
     */
    public int deleteBroadcastRoomSpecialBySpecialRoomId(Long specialRoomId);
    /**
     * 验证绑定
     *
     * @param roomId 房间（直播间）
     * @return 房间（直播间）集合
     */
    public LawRoomSpecial checkBind(Long roomId);
    /**
     * 判断房间的唯一性并获取房间类型
     *
     * @param roomId 房间（直播间）
     * @return
     */
    public String getOneByRoomId(Long roomId);
    /**
     * 判断房间的唯一性
     *
     * @param lawRoomSpecial 房间（直播间）
     * @return
     */
    public Long getRoomIdByuserId(LawRoomSpecial lawRoomSpecial);
    /**
     * 靓号绑定
     *
     * @param lawRoomSpecial 靓号管理
     * @return 结果
     */
    public int giveRoomSpecial(LawRoomSpecial lawRoomSpecial);
    /**
     * 删除靓号
     */
    int specialExpireTime(LawRoomSpecial msg);
    /**
     * 判断多个靓号是否被使用
     */
    List<Long> getBySpecialIds(List<Long> specialIds);
}
