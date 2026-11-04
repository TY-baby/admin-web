package com.feitu.treasurebox.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feitu.treasurebox.domain.*;
import com.feitu.treasurebox.mapper.MagicrecordMapper;
import com.feitu.treasurebox.service.IMagicrecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 魔法学院玩法抽奖记录Service业务层处理
 *
 * @author feitu
 * @date 2023-11-07
 */
@Service
public class MagicrecordServiceImpl extends ServiceImpl<MagicrecordMapper, Magicrecord> implements IMagicrecordService {
    @Autowired
    private MagicrecordMapper magicrecordMapper;

    /**
     * 查询魔法学院玩法抽奖记录
     *
     * @param id 魔法学院玩法抽奖记录主键
     * @return 魔法学院玩法抽奖记录
     */
    @Override
    public Magicrecord selectMagicrecordById(Long id) {
        return magicrecordMapper.selectMagicrecordById(id);
    }

    /**
     * 查询魔法学院玩法抽奖记录列表
     *
     * @param magicrecord 魔法学院玩法抽奖记录
     * @return 魔法学院玩法抽奖记录
     */
    @Override
    public List<Magicrecord> selectMagicrecordList(Magicrecord magicrecord) {
        return magicrecordMapper.selectMagicrecordList(magicrecord);
    }

    /**
     * 新增魔法学院玩法抽奖记录
     *
     * @param magicrecord 魔法学院玩法抽奖记录
     * @return 结果
     */
    @Override
    public int insertMagicrecord(Magicrecord magicrecord) {
        return magicrecordMapper.insertMagicrecord(magicrecord);
    }

    /**
     * 修改魔法学院玩法抽奖记录
     *
     * @param magicrecord 魔法学院玩法抽奖记录
     * @return 结果
     */
    @Override
    public int updateMagicrecord(Magicrecord magicrecord) {
        return magicrecordMapper.updateMagicrecord(magicrecord);
    }

    /**
     * 批量删除魔法学院玩法抽奖记录
     *
     * @param ids 需要删除的魔法学院玩法抽奖记录主键
     * @return 结果
     */
    @Override
    public int deleteMagicrecordByIds(Long[] ids) {
        return magicrecordMapper.deleteMagicrecordByIds(ids);
    }

    /**
     * 删除魔法学院玩法抽奖记录信息
     *
     * @param id 魔法学院玩法抽奖记录主键
     * @return 结果
     */
    @Override
    public int deleteMagicrecordById(Long id) {
        return magicrecordMapper.deleteMagicrecordById(id);
    }

    /**
     * 塔罗牌用户抽奖记录查询
     *
     * @param userId:用户id
     * @return
     */
    @Override
    public List<Magicrecord> getMagicrecord(Long userId) {
        List<Magicrecord> magicrecord = magicrecordMapper.getMagicrecord(userId);
        for (Magicrecord magicrecord1 : magicrecord) {
            if(magicrecord1.getWinner().intValue()==1){
                //中奖
                switch (magicrecord1.getEarningsNum().intValue()){
                    case 10:magicrecord1.setBubble("玫瑰礼盒");break;
                    case 100:magicrecord1.setBubble("小飞机");break;
                    case 1000:magicrecord1.setBubble("玫瑰小熊");break;
                }
            }else{
                magicrecord1.setBubble("未中奖");
            }
        }
        return magicrecord;
    }

    /**
     * 塔罗牌列表展示
     *
     * @return
     */
    @Override
    public List<Plcaedetalis> getTarotList() {
        return magicrecordMapper.getTarotList();
    }

    /**
     * 获取塔罗牌历史营收比
     *
     * @return
     */
    @Override
    public MagicResultVO getHistoryResult() {
        return magicrecordMapper.getHistoryResult();
    }

    /**
     * 获取塔罗牌今日营收比
     *
     * @return
     */
    @Override
    public MagicResultVO getNowResult() {
        return magicrecordMapper.getNowResult();
    }

    /**
     * 消息列表展示系统消息
     * 暂时弃用
     *
     * @return
     */
    @Override
    public NoticeVo selectOneNow() {
        SysNocticeVO sysNocticeVO1 = magicrecordMapper.selectOneNow();
        NoticeVo sysNocticeVO = new NoticeVo();
        sysNocticeVO.setStatus(sysNocticeVO1.getStatus());
        sysNocticeVO.setSysUser(sysNocticeVO1.getSysUser());
        sysNocticeVO.setNoticeTitle(sysNocticeVO1.getNoticeTitle());
        sysNocticeVO.setNoticeType(sysNocticeVO1.getNoticeType());
        sysNocticeVO.setNoticeContent(sysNocticeVO1.getNoticeContent().replaceAll("<[^>]*>", ""));
        sysNocticeVO.setRemark(sysNocticeVO1.getRemark());
        sysNocticeVO.setCreateBy(sysNocticeVO1.getCreateBy());
        Date updateTime = sysNocticeVO1.getUpdateTime();
        Long timestamp = updateTime.getTime();
        sysNocticeVO.setUpdateTime(timestamp);
        return sysNocticeVO;
    }

    /**
     * 点击查看系统消息详情
     *
     * @return
     */
    @Override
    public List<NoticeVo> clickGetDetails() {
        List<SysNocticeVO> sysNocticeVOS = magicrecordMapper.clickGetDetails();
        List<NoticeVo> noticeVos = new ArrayList<>();
        for (SysNocticeVO sysNocticeVO : sysNocticeVOS) {
            NoticeVo noticeVo = new NoticeVo();
            noticeVo.setNoticeTitle(sysNocticeVO.getNoticeTitle().replaceAll("<[^>]*>", ""));
            noticeVo.setNoticeContent(sysNocticeVO.getNoticeContent().replaceAll("<[^>]*>", ""));
            noticeVo.setRemark(sysNocticeVO.getRemark());
            noticeVo.setNoticeType(sysNocticeVO.getNoticeType());
            noticeVo.setSysUser(sysNocticeVO.getSysUser());
            noticeVo.setCreateBy(sysNocticeVO.getCreateBy());
            noticeVo.setStatus(sysNocticeVO.getStatus());
            noticeVo.setUpdateTime(sysNocticeVO.getUpdateTime().getTime());
            noticeVos.add(noticeVo);
        }
        return noticeVos;
    }

}
