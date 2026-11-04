package com.feitu.money.service.impl;

import cn.hutool.core.text.CharSequenceUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feitu.common.constant.HttpStatus;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.common.utils.DateUtils;
import com.feitu.money.domain.MoneyUserDiamond;
import com.feitu.money.domain.MoneyUserManage;
import com.feitu.money.mapper.MoneyUserDiamondMapper;
import com.feitu.money.service.IMoneyUserDiamondService;
import com.feitu.system.mapper.SysUserInformationMapper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 用户钻石Service业务层处理
 *
 * @author feitu
 * @date 2023-10-24
 */
@Service
public class MoneyUserDiamondServiceImpl extends ServiceImpl<MoneyUserDiamondMapper, MoneyUserDiamond> implements IMoneyUserDiamondService {
    @Autowired
    private MoneyUserDiamondMapper moneyUserDiamondMapper;
    @Autowired
    private SysUserInformationMapper sysUserInformationMapper;

    /**
     * 查询用户钻石
     *
     * @param id 用户钻石主键
     * @return 用户钻石
     */
    @Override
    public MoneyUserDiamond selectMoneyUserDiamondById(Long id) {
        return moneyUserDiamondMapper.selectMoneyUserDiamondById(id);
    }

    @Override
    public MoneyUserDiamond getByUserId(Long userId) {
        if (userId == null) {
            return new MoneyUserDiamond();
        }
        return super.getOne(Wrappers.<MoneyUserDiamond>lambdaQuery().eq(MoneyUserDiamond::getUserId, userId));
    }

    /**
     * 查询用户钻石列表
     *
     * @return 用户钻石
     */
    @Override
    public TableDataInfo selectMoneyUserDiamondList(Long userId) {
        List<MoneyUserManage> moneyUserManages = this.baseMapper.selectMoneyUserManage(userId);
        //获取分页数据
        PageInfo<MoneyUserManage> pageInfo = new PageInfo<>(moneyUserManages);

        //数据处理
        List<MoneyUserManage> collect = pageInfo.getList().stream()
                .map(m -> {
                    String accumulate = m.getAccumulate();
                    //处理数据累计字段
                    if (CharSequenceUtil.isNotEmpty(accumulate)) {
                        String[] split = accumulate.split(",");
                        Arrays.stream(split).forEach(a -> {
                            String[] split1 = a.split(":");
                            switch (split1[0]) {
                                case "gift":
                                    m.setAccumulatedGift(new BigDecimal(split1[1]));
                                    break;
                                case "box":
                                    m.setAccumulatedBox(new BigDecimal(split1[1]));
                                    break;
                                case "exchange":
                                    m.setAccumulatedExchange(new BigDecimal(split1[1]));
                                    break;
                                default:
                                    m.setAccumulatedOther(m.getAccumulatedOther().add(new BigDecimal(split1[1])));
                                    break;
                            }
                        });
                    }
                    //组合活动累计消费数据
                    m.setAccumulatedActivity(m.getStarCoinTotal().add(m.getStarCoinConsumeTotal()));

                    //计算活动获得累计
                    BigDecimal subtract = m.getStarCoinTotal().subtract(m.getAccumulatedExchange());
                    m.setStarCoinTotal(subtract.compareTo(BigDecimal.ZERO) > 0 ? subtract : BigDecimal.ZERO);

                    return m;
                }).collect(Collectors.toList());
        return getDataTable(collect, pageInfo);

    }

    protected TableDataInfo getDataTable(List<?> list, PageInfo pageInfo) {
        TableDataInfo rspData = new TableDataInfo();
        rspData.setCode(HttpStatus.SUCCESS);
        rspData.setMsg("查询成功");
        rspData.setRows(list);
        rspData.setTotal(pageInfo.getTotal());
        return rspData;
    }

    /**
     * 新增用户钻石
     *
     * @param moneyUserDiamond 用户钻石
     * @return 结果
     */
    @Override
    public int insertMoneyUserDiamond(MoneyUserDiamond moneyUserDiamond) {
        return moneyUserDiamondMapper.insertMoneyUserDiamond(moneyUserDiamond);
    }

    /**
     * 修改用户钻石
     *
     * @param moneyUserDiamond 用户钻石
     * @return 结果
     */
    @Override
    public int updateMoneyUserDiamond(MoneyUserDiamond moneyUserDiamond) {
        moneyUserDiamond.setUpdateTime(DateUtils.getNowDate());
        return moneyUserDiamondMapper.updateMoneyUserDiamond(moneyUserDiamond);
    }

    /**
     * 批量删除用户钻石
     *
     * @param ids 需要删除的用户钻石主键
     * @return 结果
     */
    @Override
    public int deleteMoneyUserDiamondByIds(Long[] ids) {
        return moneyUserDiamondMapper.deleteMoneyUserDiamondByIds(ids);
    }

    /**
     * 删除用户钻石信息
     *
     * @param id 用户钻石主键
     * @return 结果
     */
    @Override
    public int deleteMoneyUserDiamondById(Long id) {
        return moneyUserDiamondMapper.deleteMoneyUserDiamondById(id);
    }
}
