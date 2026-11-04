package com.feitu.broadcast.service.impl;

import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.feitu.broadcast.domain.BroadcastSerial;
import com.feitu.broadcast.mapper.BroadcastSerialMapper;
import com.feitu.broadcast.service.IBroadcastSerialService;
import com.feitu.broadcast.utils.ResultUtiles;
import com.feitu.common.exception.base.BaseException;
import com.feitu.common.exception.base.TransactionalExcepion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.feitu.broadcast.mapper.BroadcastRoleArrangeMapper;
import com.feitu.broadcast.domain.BroadcastRoleArrange;
import com.feitu.broadcast.service.IBroadcastRoleArrangeService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.transaction.annotation.Transactional;

import static com.feitu.broadcast.constant.CURDConstant.DELETE;
import static com.feitu.broadcast.constant.CURDConstant.INSERT;
import static com.feitu.common.constant.NumberConstant.*;

/**
 * 主持人管理Service业务层处理
 *
 * @author LJ
 * @date 2023-11-14
 */
@Service
public class BroadcastRoleArrangeServiceImpl extends ServiceImpl<BroadcastRoleArrangeMapper, BroadcastRoleArrange> implements IBroadcastRoleArrangeService {
    @Autowired
    public BroadcastRoleArrangeMapper broadcastRoleArrangeMapper;
    @Autowired
    public BroadcastRoomRoleServiceImpl broadcastRoomRoleService;
    @Autowired
    public IBroadcastSerialService iBroadcastSerialService;
    @Autowired
    private BroadcastSerialMapper broadcastSerialMapper;

    /**
     * 查询主持人管理
     *
     * @param arrangeId 主持人管理主键
     * @return 主持人管理
     */
    @Override
    public BroadcastRoleArrange selectBroadcastRoleArrangeByArrangeId(Long arrangeId) {
        return broadcastRoleArrangeMapper.selectBroadcastRoleArrangeByArrangeId(arrangeId);
    }

    /**
     * 查询角色管理列表
     */
    @Override
    public List<BroadcastRoleArrange> findByRoleId(String roomRoleKey, Long roomId) {
        List<BroadcastRoleArrange> byRoleId = broadcastRoleArrangeMapper.findByRoleId(roomRoleKey, roomId);

        return byRoleId;
    }

    /**
     * 查询主持人管理列表
     *
     * @param broadcastRoleArrange 主持人管理
     * @return 主持人管理
     */
    @Override
    public List<BroadcastRoleArrange> selectBroadcastRoleArrangeList(BroadcastRoleArrange broadcastRoleArrange) {
        return broadcastRoleArrangeMapper.selectBroadcastRoleArrangeList(broadcastRoleArrange);
    }

    /**
     * 新增主持人管理
     *
     * @param broadcastRoleArrange 主持人管理
     * @return 结果
     */
    @Override
    public int insertBroadcastRoleArrange(BroadcastRoleArrange broadcastRoleArrange) {
        return broadcastRoleArrangeMapper.insertBroadcastRoleArrange(broadcastRoleArrange);
    }

    /**
     * 修改主持人管理
     *
     * @param broadcastRoleArrange 主持人管理
     * @return 结果
     */
    @Override
    public int updateBroadcastRoleArrange(BroadcastRoleArrange broadcastRoleArrange) {
        return broadcastRoleArrangeMapper.updateBroadcastRoleArrange(broadcastRoleArrange);
    }

    /**
     * 批量删除主持人管理
     *
     * @param arrangeIds 需要删除的主持人管理主键
     * @return 结果
     */
    @Override
    public int deleteBroadcastRoleArrangeByArrangeIds(Long[] arrangeIds) {
        return broadcastRoleArrangeMapper.deleteBroadcastRoleArrangeByArrangeIds(arrangeIds);
    }

    /**
     * 删除主持人管理信息
     *
     * @param arrangeId 主持人管理主键
     * @return 结果
     */
    @Override
    public int deleteBroadcastRoleArrangeByArrangeId(Long arrangeId) {
        return broadcastRoleArrangeMapper.deleteBroadcastRoleArrangeByArrangeId(arrangeId);
    }

    @Override
    @Transactional(rollbackFor = RuntimeException.class)
    public String operateRole(BroadcastRoleArrange broadcastRoleArrange) {
        String key = broadcastRoleArrange.getRoomRoleKey();
        if (!broadcastRoleArrange.getRoomRoleKey().isEmpty()) {
            Long roleId = broadcastRoomRoleService.findByRoomRoleKey(key);
            broadcastRoleArrange.setRoleId(roleId);
        }
        LambdaQueryWrapper<BroadcastRoleArrange> lambd = new LambdaQueryWrapper<>();
        lambd.eq(BroadcastRoleArrange::getRoleId, broadcastRoleArrange.getRoleId())
                .eq(BroadcastRoleArrange::getRoomId, broadcastRoleArrange.getRoomId())
                .eq(BroadcastRoleArrange::getUserId, broadcastRoleArrange.getUserId());
        BroadcastRoleArrange bra = broadcastRoleArrangeMapper.selectOne(lambd);
        int i = 0;
        //设置主持人
        try {
            if (bra == null) {
                i = broadcastRoleArrangeMapper.insert(broadcastRoleArrange);
                return i == 0 ? "设置失败" : "设置成功";
            }
            if (ZERO == broadcastRoleArrange.getOperateStatus())
                throw new BaseException(String.format("当前用户已设置%s，请勿重复设置", broadcastRoleArrange.getRoleName()));
            //保存修改记录
            broadcastRoleArrangeMapper.addLog(bra.getArrangeId());
            //取消主持人
            i = broadcastRoleArrangeMapper.deleteById(bra.getArrangeId());
//            Long userId = broadcastRoleArrange.getUserId();
//            Long roomId = broadcastRoleArrange.getRoomId();
//            BroadcastSerial br = broadcastSerialMapper.checkMaishang(userId);
//            if (br != null && br.getSerialValue().equals(ONE_STRING)) {
//                BroadcastSerial broadcastSerial = new BroadcastSerial();
//                broadcastSerial.setRoomId(roomId);
//                broadcastSerial.setUserId(userId);
//                broadcastSerial.setSerialStatus(ZERO_STRING);
//                broadcastSerial.setMikeStatus(ZERO_STRING);
//                broadcastSerial.setSerialId(br.getSerialId());
//                broadcastSerial.setDebutLogId(broadcastRoleArrange.getDebutLogId());
//                i = iBroadcastSerialService.downMike(broadcastSerial);
//                return i == 0 ? "0":"1";
//            }
        } catch (TransactionalExcepion transactionalExcepion) {
            transactionalExcepion.printStackTrace();
        }
        return i == 0 ? "取消失败" : "取消成功";
    }

    /**
     * 验证用户是否为房间主持人
     */
    public List<BroadcastRoleArrange> checkUserIdForRoom(BroadcastRoleArrange broadcastRoleArrange) {
        return broadcastRoleArrangeMapper.checkUserIdForRoom(broadcastRoleArrange);
    }
}
