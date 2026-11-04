package com.feitu.titivate.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.titivate.domain.AttireShop;
import com.feitu.titivate.domain.dto.GiveAttireShopDTO;

import java.util.List;

/**
 * 装扮列Service接口
 *
 * @author feitu
 * @date 2023-10-12
 */
public interface IAttireShopService{
    /**
     * 查询装扮列
     *
     * @param id 装扮列主键
     * @return 装扮列
     */
    public AttireShop selectAttireShopById(Long id);

    /**
     * 查询装扮列列表
     *
     * @param attireShop 装扮列
     * @return 装扮列集合
     */
    public List<AttireShop> selectAttireShopList(AttireShop attireShop);

    /**
     * 新增装扮列
     *
     * @param attireShop 装扮列
     * @return 结果
     */
    public int insertAttireShop(AttireShop attireShop);

    /**
     * 修改装扮列
     *
     * @param attireShop 装扮列
     * @return 结果
     */
    public int updateAttireShop(AttireShop attireShop);

    /**
     * 批量删除装扮列
     *
     * @param ids 需要删除的装扮列主键集合
     * @return 结果
     */
    public int deleteAttireShopByIds(Long[] ids);

    /**
     * 删除装扮列信息
     *
     * @param id 装扮列主键
     * @return 结果
     */
    public int deleteAttireShopById(Long id);

    List<AttireShop> getShopList();

    String handleGrounding(List<Long> ids);

    String undercarriage(List<Long> ids);

    List<AttireShop> getAppAttireList(Long type);

    int payment(AttireShop attireShop);

    String giveAttire(GiveAttireShopDTO giveAttireShopDTO);

    boolean paymentAttire(Long userId);

}
