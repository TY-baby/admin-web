package com.feitu.treasurebox.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.lottery.domain.GashaopnRecordDTO;
import com.feitu.treasurebox.domain.Gashapon;
import com.feitu.treasurebox.domain.GashaponResultVO;
import com.feitu.treasurebox.domain.Gashaponrecord;
import com.feitu.treasurebox.mapper.GashaponMapper;
import com.feitu.treasurebox.mapper.GashaponrecordMapper;
import com.feitu.treasurebox.service.IGashaponrecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * 扭蛋机抽奖记录Service业务层处理
 *
 * @author feitu
 * @date 2023-11-22
 */
@Service
public class GashaponrecordServiceImpl extends ServiceImpl<GashaponrecordMapper, Gashaponrecord> implements IGashaponrecordService {

    @Autowired
    private GashaponrecordMapper gashaponrecordMapper;
    @Autowired
    private GashaponMapper gashaponMapper;

    /**
     * 查询扭蛋机抽奖记录
     *
     * @param id 扭蛋机抽奖记录主键
     * @return 扭蛋机抽奖记录
     */
    @Override
    public Gashaponrecord selectGashaponrecordById(Long id) {
        return gashaponrecordMapper.selectGashaponrecordById(id);
    }

    /**
     * 查询扭蛋机抽奖记录列表
     *
     * @param gashaponrecord 扭蛋机抽奖记录
     * @return 扭蛋机抽奖记录
     */
    @Override
    public List<Gashaponrecord> selectGashaponrecordList(Gashaponrecord gashaponrecord) {
        return gashaponrecordMapper.selectGashaponrecordList(gashaponrecord);
    }

    /**
     * 新增扭蛋机抽奖记录
     *
     * @param gashaponrecord 扭蛋机抽奖记录
     * @return 结果
     */
    @Override
    public int insertGashaponrecord(Gashaponrecord gashaponrecord) {
            return gashaponrecordMapper.insertGashaponrecord(gashaponrecord);
    }

    /**
     * 修改扭蛋机抽奖记录
     *
     * @param gashaponrecord 扭蛋机抽奖记录
     * @return 结果
     */
    @Override
    public int updateGashaponrecord(Gashaponrecord gashaponrecord) {
        return gashaponrecordMapper.updateGashaponrecord(gashaponrecord);
    }

    /**
     * 批量删除扭蛋机抽奖记录
     *
     * @param ids 需要删除的扭蛋机抽奖记录主键
     * @return 结果
     */
    @Override
    public int deleteGashaponrecordByIds(Long[] ids) {
        return gashaponrecordMapper.deleteGashaponrecordByIds(ids);
    }

    /**
     * 删除扭蛋机抽奖记录信息
     *
     * @param id 扭蛋机抽奖记录主键
     * @return 结果
     */
    @Override
    public int deleteGashaponrecordById(Long id) {
        return gashaponrecordMapper.deleteGashaponrecordById(id);
    }

    /**
     * 根据房间id查询游戏记录
     * @param roomId
     * @return
     */
    @Override
    public List<Gashaponrecord> getListByRoomId(Long roomId) {
        return gashaponrecordMapper.getListByRoomId(roomId);
    }

    /**
     * 查询用户的所有游戏记录
     * @param userId
     * @return
     */
    @Override
    public List<Gashaponrecord> getListByUserId(Long userId) {
        return gashaponrecordMapper.getListByUserId(userId);
    }

    /**
     * 查询所有用户的中奖记录
     * @return
     */
    @Override
    @Lazy
    public List<GashaopnRecordDTO> getListAll() {
        Long userId = SecurityUtils.getUserId();
        List<Gashaponrecord> listAll = gashaponrecordMapper.findList(userId);
        List<GashaopnRecordDTO> list = new ArrayList<>();
        for (Gashaponrecord gashaponrecord : listAll) {
            String num = new String();
            GashaopnRecordDTO dto = new GashaopnRecordDTO();
            dto.setUserId(userId);
            dto.setWinner(gashaponrecord.getWinner());
            dto.setBatchNum(gashaponrecord.getBatchNum());
            dto.setPayMoney(gashaponrecord.getPayMoney());
            dto.setLuckGashapon(gashaponrecord.getLuckGashapon());
            dto.setPrizeCurrency(gashaponrecord.getPrizeCurrency());
            Gashapon gash = gashaponMapper.selectGashaponById(gashaponrecord.getLuckGashapon());
            dto.setLuckGashaponColor(gash.getColor());
            dto.setUserDefined(gashaponrecord.getUserDefined());
            dto.setWriteMoment(gashaponrecord.getWriteMoment());
            dto.setRoomId(gashaponrecord.getRoomId());
            String[] split = gashaponrecord.getPositionSelected().split(",");
            Long[] longArray = new Long[split.length];
            for (int i = 0; i < split.length; i++) {
                longArray[i] = Long.parseLong(split[i]);
            }
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < longArray.length; i++) {
                Gashapon gashapon = gashaponMapper.selectGashaponById(longArray[i]);
                sb.append(gashapon.getColor());
                if (i != longArray.length - 1) {
                    sb.append(",");
                }
            }
            dto.setGashapons(sb.toString());
            list.add(dto);
        }
        return list;
    }

    /**
     * 根据批号和用户id查询当前玩家的中奖记录
     * @param userId 用户id
     * @param batchNum 批号
     * @return
     */
    @Override
    public Gashaponrecord getUserWinInformation(Long userId, String batchNum) {
        Gashaponrecord userWinInformation = gashaponrecordMapper.getUserWinInformation(userId, batchNum);
        return userWinInformation;
    }

    /**
     * 根据批号查询所有中奖信息
     * @param batchNum 批号
     * @return
     */
    @Override
    public List<Gashaponrecord> getByBatchNum(String batchNum) {
        return gashaponrecordMapper.getByBatchNum(batchNum);
    }

    /**
     * 滚动历史中奖扭蛋展示
     * @return
     */
    @Override
    public List<Gashapon> gashaponrecordService() {
        List<Gashapon> gashapons = gashaponrecordMapper.gashaponrecordService();
        if(gashapons.size() < 5){
            List<Gashapon> luckGashapon = gashaponMapper.selectAll();
            int size = 5 - gashapons.size();
            for (int i = 0; i < size; i++) {
                Gashapon gashapon = new Gashapon();
                gashapon.setGashaponName(luckGashapon.get(i).getGashaponName());
                gashapon.setPic(luckGashapon.get(i).getPic());
                gashapon.setId(luckGashapon.get(i).getId());
                gashapons.add(gashapon);
            }
        }
        return gashapons;
    }

    /**
     * 查询扭蛋机历史记录营收比
     * @return
     */
    @Override
    public GashaponResultVO gashaponRevenueRatioHistory() {
        return gashaponrecordMapper.gashaponRevenueRatioHistory();
    }

    /**
     * 查询扭蛋机今日记录营收比
     * @return
     */
    @Override
    public GashaponResultVO gashaponRevenueRatioNow() {
        return gashaponrecordMapper.gashaponRevenueRatioNow();
    }

}
