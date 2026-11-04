package com.feitu.law.service.impl;

import java.util.List;

import com.feitu.law.domain.LawSpecial;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.feitu.law.mapper.LawRoomSpecialMapper;
import com.feitu.law.domain.LawRoomSpecial;
import com.feitu.law.service.ILawRoomSpecialService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

/**
 * 个人，大厅靓号中间Service业务层处理
 *
 * @author LJ
 * @date 2023-12-02
 */
@Service
public class LawRoomSpecialServiceImpl extends ServiceImpl<LawRoomSpecialMapper, LawRoomSpecial> implements ILawRoomSpecialService {
    @Autowired
    private LawRoomSpecialMapper lawRoomSpecialMapper;

    /**
     * 查询个人，大厅靓号中间
     *
     * @param specialRoomId 个人，大厅靓号中间主键
     * @return 个人，大厅靓号中间
     */
    @Override
    public LawRoomSpecial selectBroadcastRoomSpecialBySpecialRoomId(Long specialRoomId) {
        return lawRoomSpecialMapper.selectBroadcastRoomSpecialBySpecialRoomId(specialRoomId);
    }

    /**
     * 查询个人，大厅靓号中间列表
     *
     * @param lawRoomSpecial 个人，大厅靓号中间
     * @return 个人，大厅靓号中间
     */
    @Override
    public List<LawRoomSpecial> selectBroadcastRoomSpecialList(LawRoomSpecial lawRoomSpecial) {
        return lawRoomSpecialMapper.selectBroadcastRoomSpecialList(lawRoomSpecial);
    }

    /**
     * 新增个人，大厅靓号中间
     *
     * @param lawRoomSpecial 个人，大厅靓号中间
     * @return 结果
     */
    @Override
    public int insertBroadcastRoomSpecial(LawRoomSpecial lawRoomSpecial) {
            return lawRoomSpecialMapper.insertBroadcastRoomSpecial(lawRoomSpecial);
    }

    /**
     * 修改个人，大厅靓号中间
     *
     * @param lawRoomSpecial 个人，大厅靓号中间
     * @return 结果
     */
    @Override
    public int updateBroadcastRoomSpecial(LawRoomSpecial lawRoomSpecial) {
        return lawRoomSpecialMapper.updateBroadcastRoomSpecial(lawRoomSpecial);
    }

    /**
     * 批量删除个人，大厅靓号中间
     *
     * @param specialRoomIds 需要删除的个人，大厅靓号中间主键
     * @return 结果
     */
    @Override
    public int deleteBroadcastRoomSpecialBySpecialRoomIds(Long[] specialRoomIds) {
        return lawRoomSpecialMapper.deleteBroadcastRoomSpecialBySpecialRoomIds(specialRoomIds);
    }

    /**
     * 删除个人，大厅靓号中间信息
     *
     * @param specialRoomId 个人，大厅靓号中间主键
     * @return 结果
     */
    @Override
    public int deleteBroadcastRoomSpecialBySpecialRoomId(Long specialRoomId) {
        return lawRoomSpecialMapper.deleteBroadcastRoomSpecialBySpecialRoomId(specialRoomId);
    }

    /**
     * 验证绑定
     *
     * @param roomId 房间（直播间）
     * @return 房间（直播间）集合
     */
    public LawRoomSpecial checkBind(Long roomId){
        return lawRoomSpecialMapper.checkBind(roomId);
    }

    /**
     * 判断房间的唯一性
     *
     * @param roomId 房间（直播间）
     * @return
     */
    public String getOneByRoomId(Long roomId){
        return lawRoomSpecialMapper.getOneByRoomId(roomId);
    }

    /**
     * 判断房间的唯一性
     *
     * @param lawRoomSpecial 房间（直播间）
     * @return
     */
    public Long getRoomIdByuserId(LawRoomSpecial lawRoomSpecial){
        return lawRoomSpecialMapper.getRoomIdByuserId(lawRoomSpecial);
    }
    /**
     * 靓号绑定
     *
     * @param lawRoomSpecial 靓号管理
     * @return 结果
     */
    public int giveRoomSpecial(LawRoomSpecial lawRoomSpecial){
        return lawRoomSpecialMapper.giveRoomSpecial(lawRoomSpecial);
    };
    //删除靓号
    public int specialExpireTime(LawRoomSpecial msg){
        return lawRoomSpecialMapper.specialExpireTime(msg);
    }
    /**
     * 判断多个靓号是否被使用
     */
    public List<Long> getBySpecialIds(List<Long> specialIds){
        return lawRoomSpecialMapper.getBySpecialIds(specialIds);
    }
}
