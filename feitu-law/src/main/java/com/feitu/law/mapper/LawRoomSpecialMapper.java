package com.feitu.law.mapper;

import java.util.List;
import com.feitu.law.domain.LawRoomSpecial;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.feitu.law.domain.LawSpecial;

/**
 * 个人，大厅靓号中间Mapper接口
 * 
 * @author LJ
 * @date 2023-12-02
 */
public interface LawRoomSpecialMapper extends BaseMapper<LawRoomSpecial>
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
     * 删除个人，大厅靓号中间
     *
     * @param specialRoomId 个人，大厅靓号中间主键
     * @return 结果
     */
    public int deleteBroadcastRoomSpecialBySpecialRoomId(Long specialRoomId);

    /**
     * 批量删除个人，大厅靓号中间
     *
     * @param specialRoomIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBroadcastRoomSpecialBySpecialRoomIds(Long[] specialRoomIds);

    /**
     * 验证绑定
     *
     * @param roomId 房间（直播间）
     * @return 房间（直播间）集合
     */
    public LawRoomSpecial checkBind(Long roomId);
    /**
     * 判断房间的唯一性
     *
     * @param roomId 房间（直播间）
     * @return
     */
    public String getOneByRoomId(Long roomId);

    public String getList();

    /**
     * 靓号绑定
     *
     * @param lawRoomSpecial 靓号管理
     * @return 结果
     */
    public int giveRoomSpecial(LawRoomSpecial lawRoomSpecial);
    //删除靓号
    int specialExpireTime(LawRoomSpecial msg);
    /**
     * 判断房间的唯一性
     *
     * @param lawRoomSpecial 房间（直播间）
     * @return
     */
    public Long getRoomIdByuserId(LawRoomSpecial lawRoomSpecial);
    /**
     * 判断多个靓号是否被使用
     */
    public List<Long> getBySpecialIds(List<Long> specialIds);
}
