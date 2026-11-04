package com.feitu.treasurebox.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.treasurebox.domain.MagicResultVO;
import com.feitu.treasurebox.domain.Magicrecord;
import com.feitu.treasurebox.domain.NoticeVo;
import com.feitu.treasurebox.domain.Plcaedetalis;

import java.util.List;

/**
 * 魔法学院玩法抽奖记录Service接口
 *
 * @author feitu
 * @date 2023-11-07
 */
public interface IMagicrecordService extends IService<Magicrecord>
{
    /**
     * 查询魔法学院玩法抽奖记录
     *
     * @param id 魔法学院玩法抽奖记录主键
     * @return 魔法学院玩法抽奖记录
     */
    public Magicrecord selectMagicrecordById(Long id);

    /**
     * 查询魔法学院玩法抽奖记录列表
     *
     * @param magicrecord 魔法学院玩法抽奖记录
     * @return 魔法学院玩法抽奖记录集合
     */
    public List<Magicrecord> selectMagicrecordList(Magicrecord magicrecord);

    /**
     * 新增魔法学院玩法抽奖记录
     *
     * @param magicrecord 魔法学院玩法抽奖记录
     * @return 结果
     */
    public int insertMagicrecord(Magicrecord magicrecord);

    /**
     * 修改魔法学院玩法抽奖记录
     *
     * @param magicrecord 魔法学院玩法抽奖记录
     * @return 结果
     */
    public int updateMagicrecord(Magicrecord magicrecord);

    /**
     * 批量删除魔法学院玩法抽奖记录
     *
     * @param ids 需要删除的魔法学院玩法抽奖记录主键集合
     * @return 结果
     */
    public int deleteMagicrecordByIds(Long[] ids);

    /**
     * 删除魔法学院玩法抽奖记录信息
     *
     * @param id 魔法学院玩法抽奖记录主键
     * @return 结果
     */
    public int deleteMagicrecordById(Long id);

    /**
     * 塔罗牌用户抽奖记录查询
     * @param userId:用户id
     * @return
     */
    List<Magicrecord> getMagicrecord(Long userId);

    /**
     * 塔罗牌列表展示
     * @return
     */
    List<Plcaedetalis> getTarotList();

    /**
     * 获取塔罗牌历史营收比
     * @return
     */
    MagicResultVO getHistoryResult();

    /**
     * 获取塔罗牌今日营收比
     * @return
     */
    MagicResultVO getNowResult();

    /**
     * 消息列表展示系统消息
     * 暂时弃用
     * @return
     */
    NoticeVo selectOneNow();

    /**
     * 点击查看系统消息详情
     * @return
     */
    List<NoticeVo> clickGetDetails();
}
