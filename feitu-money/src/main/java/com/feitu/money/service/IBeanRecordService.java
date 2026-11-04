package com.feitu.money.service;

import java.util.List;
import com.feitu.money.domain.BeanRecord;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * 主播收益记录Service接口
 * 
 * @author feitu
 * @date 2024-01-31
 */
public interface IBeanRecordService extends IService<BeanRecord>
{
    /**
     * 查询主播收益记录
     * 
     * @param id 主播收益记录主键
     * @return 主播收益记录
     */
    public BeanRecord selectBeanRecordById(Long id);

    /**
     * 查询主播收益记录列表
     * 
     * @param beanRecord 主播收益记录
     * @return 主播收益记录集合
     */
    public List<BeanRecord> selectBeanRecordList(BeanRecord beanRecord);

    /**
     * 新增主播收益记录
     * 
     * @param beanRecord 主播收益记录
     * @return 结果
     */
    public int insertBeanRecord(BeanRecord beanRecord);

    /**
     * 修改主播收益记录
     * 
     * @param beanRecord 主播收益记录
     * @return 结果
     */
    public int updateBeanRecord(BeanRecord beanRecord);

    /**
     * 批量删除主播收益记录
     * 
     * @param ids 需要删除的主播收益记录主键集合
     * @return 结果
     */
    public int deleteBeanRecordByIds(Long[] ids);

    /**
     * 删除主播收益记录信息
     * 
     * @param id 主播收益记录主键
     * @return 结果
     */
    public int deleteBeanRecordById(Long id);
}
