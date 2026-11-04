package com.feitu.money.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.money.domain.MoneyUserDiamond;

/**
 * 用户钻石Service接口
 *
 * @author feitu
 * @date 2023-10-24
 */
public interface IMoneyUserDiamondService extends IService<MoneyUserDiamond> {
    /**
     * 查询用户钻石
     *
     * @param id 用户钻石主键
     * @return 用户钻石
     */
    public MoneyUserDiamond selectMoneyUserDiamondById(Long id);

    /**
     * 根据用户id查余额
     *
     * @param userId 用户id
     * @return 钻石余额
     * @author panda
     */
    MoneyUserDiamond getByUserId(Long userId);

    /**
     * 查询用户钻石列表
     *
     * @return 用户钻石集合
     */
    public TableDataInfo selectMoneyUserDiamondList(Long userId);

    /**
     * 新增用户钻石
     *
     * @param moneyUserDiamond 用户钻石
     * @return 结果
     */
    public int insertMoneyUserDiamond(MoneyUserDiamond moneyUserDiamond);

    /**
     * 修改用户钻石
     *
     * @param moneyUserDiamond 用户钻石
     * @return 结果
     */
    public int updateMoneyUserDiamond(MoneyUserDiamond moneyUserDiamond);

    /**
     * 批量删除用户钻石
     *
     * @param ids 需要删除的用户钻石主键集合
     * @return 结果
     */
    public int deleteMoneyUserDiamondByIds(Long[] ids);

    /**
     * 删除用户钻石信息
     *
     * @param id 用户钻石主键
     * @return 结果
     */
    public int deleteMoneyUserDiamondById(Long id);
}
