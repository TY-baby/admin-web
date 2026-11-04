package com.feitu.money.mapper;

import java.util.List;
import com.feitu.money.domain.MoneyUserDiamond;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.feitu.money.domain.MoneyUserManage;
import org.apache.ibatis.annotations.Param;

/**
 * 用户钻石Mapper接口
 * 
 * @author feitu
 * @date 2023-10-24
 */
public interface MoneyUserDiamondMapper extends BaseMapper<MoneyUserDiamond>
{
    /**
     * 查询用户钻石
     * 
     * @param id 用户钻石主键
     * @return 用户钻石
     */
    public MoneyUserDiamond selectMoneyUserDiamondById(Long id);

    /**
     * @param userId 用户id
     * @return java.util.List<com.feitu.money.domain.MoneyUserManage>
     * @Date 2024/2/22 15:11
     * @Author Predator
     * @Description 统计指定用户的账户数据 为null查询全部
     **/
    public List<MoneyUserManage> selectMoneyUserManage(Long userId);

    /**
     * 查询用户钻石列表
     * 
     * @param moneyUserDiamond 用户钻石
     * @return 用户钻石集合
     */
    public List<MoneyUserDiamond> selectMoneyUserDiamondList(MoneyUserDiamond moneyUserDiamond);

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
     * 删除用户钻石
     * 
     * @param id 用户钻石主键
     * @return 结果
     */
    public int deleteMoneyUserDiamondById(Long id);

    /**
     * 批量删除用户钻石
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMoneyUserDiamondByIds(Long[] ids);

    /**
     * @param userId 用户id
     * @param money 增加金额
     * @return boolean
     * @Date 2024/2/29 11:02
     * @Author Predator
     * @Description 增加用户兔币
     **/
    boolean addDiamondNum(@Param("userId") Long userId, @Param("money") String money);
}
