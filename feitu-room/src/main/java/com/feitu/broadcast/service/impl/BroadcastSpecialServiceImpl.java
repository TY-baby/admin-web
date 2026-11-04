package com.feitu.broadcast.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feitu.broadcast.config.RoomCustomSender;
import com.feitu.broadcast.domain.BroadcastSpecial;
import com.feitu.broadcast.mapper.BroadcastSpecialMapper;
import com.feitu.broadcast.service.IBroadcastSpecialService;
import com.feitu.common.exception.base.BaseException;
import com.feitu.common.utils.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;

import static com.feitu.broadcast.constant.BaseConstans.SPECIAL_MESS_3;

/**
 * 靓号管理Service业务层处理
 *
 * @author feitu
 * @date 2023-10-19
 */
@Service
public class BroadcastSpecialServiceImpl extends ServiceImpl<BroadcastSpecialMapper, BroadcastSpecial> implements IBroadcastSpecialService {
    @Autowired
    private BroadcastSpecialMapper broadcastSpecialMapper;
    @Autowired
    private RoomCustomSender roomCustomSender;

    /**
     * 查询靓号管理
     *
     * @param specialId 靓号管理主键
     * @return 靓号管理
     */
    @Override
    public BroadcastSpecial selectBroadcastSpecialBySpecialId(Long specialId) {
        return broadcastSpecialMapper.selectById(specialId);
    }

    /**
     * 查询靓号管理列表
     *
     * @param broadcastSpecial 靓号管理
     * @return 靓号管理
     */
    @Override
    public List<BroadcastSpecial> selectBroadcastSpecialList(BroadcastSpecial broadcastSpecial) {
        return broadcastSpecialMapper.selectBroadcastSpecialList(broadcastSpecial);
    }

    /**
     * 新增靓号管理
     *
     * @param broadcastSpecial 靓号管理
     * @return 结果
     */
    @Override
    public int insertBroadcastSpecial(BroadcastSpecial broadcastSpecial) {
        LambdaQueryWrapper<BroadcastSpecial> lam=new LambdaQueryWrapper<>();
        lam.eq(BroadcastSpecial::getSpecialValue,broadcastSpecial.getSpecialValue());
        lam.eq(BroadcastSpecial::getSpecialType,broadcastSpecial.getSpecialType());
        BroadcastSpecial one =   broadcastSpecialMapper.selectOne(lam);
        if (one!=null)throw new BaseException(String.format(SPECIAL_MESS_3,broadcastSpecial.getSpecialValue()));
        broadcastSpecial.setCreateBy(SecurityUtils.getUserId());

        return broadcastSpecialMapper.insert(broadcastSpecial);
    }

    /**
     * 修改靓号管理
     *
     * @param broadcastSpecial 靓号管理
     * @return 结果
     */
    @Override
    public int updateBroadcastSpecial(BroadcastSpecial broadcastSpecial) {
        broadcastSpecial.setSpecialValue(null);
        broadcastSpecial.setUpdateBy(SecurityUtils.getUserId());
        int i = broadcastSpecialMapper.updateById(broadcastSpecial);
        return i;
    }
    /**
     * 靓号绑定
     *
     * @param broadcastSpecial 靓号管理
     * @return 结果
     */
    @Override
    public int giveSpecial(BroadcastSpecial broadcastSpecial) {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime localDateTime = LocalDateTime.now().plusDays(broadcastSpecial.getSpecialSustain());
        broadcastSpecial.setBuyTime(now);
        broadcastSpecial.setExpireTime(localDateTime);
        int i = broadcastSpecialMapper.giveSpecial(broadcastSpecial);
        Date date1 = Date.from(localDateTime.atZone(ZoneId.of("Asia/Shanghai")).toInstant());
        Date date2 = Date.from(now.atZone(ZoneId.of("Asia/Shanghai")).toInstant());
        Long time = date1.getTime() - date2.getTime();
        roomCustomSender.sendMsg(broadcastSpecial,time);
        return i;
    }

    /**
     * 批量删除靓号管理
     *
     * @param specialIds 需要删除的靓号管理主键
     * @return 结果
     */
    @Override
    public int deleteBroadcastSpecialBySpecialIds(List<Long> specialIds) {
        return broadcastSpecialMapper.deleteBatchIds(specialIds);
    }

    /**
     * 删除靓号管理信息
     *
     * @param specialId 靓号管理主键
     * @return 结果
     */
    @Override
    public int deleteBroadcastSpecialBySpecialId(Long specialId) {
        return broadcastSpecialMapper.deleteById(specialId);
    }
}
