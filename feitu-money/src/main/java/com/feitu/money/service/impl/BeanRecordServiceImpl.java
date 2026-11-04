package com.feitu.money.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.feitu.money.mapper.BeanRecordMapper;
import com.feitu.money.domain.BeanRecord;
import com.feitu.money.service.IBeanRecordService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

/**
 * 主播收益记录Service业务层处理
 *
 * @author feitu
 * @date 2024-01-31
 */
@Service
public class BeanRecordServiceImpl extends ServiceImpl<BeanRecordMapper, BeanRecord> implements IBeanRecordService {
    @Autowired
    private BeanRecordMapper beanRecordMapper;

    /**
     * 查询主播收益记录
     *
     * @param id 主播收益记录主键
     * @return 主播收益记录
     */
    @Override
    public BeanRecord selectBeanRecordById(Long id) {
        return beanRecordMapper.selectBeanRecordById(id);
    }

    /**
     * 查询主播收益记录列表
     *
     * @param beanRecord 主播收益记录
     * @return 主播收益记录
     */
    @Override
    public List<BeanRecord> selectBeanRecordList(BeanRecord beanRecord) {
        return beanRecordMapper.selectBeanRecordList(beanRecord);
    }

    /**
     * 新增主播收益记录
     *
     * @param beanRecord 主播收益记录
     * @return 结果
     */
    @Override
    public int insertBeanRecord(BeanRecord beanRecord) {
            return beanRecordMapper.insertBeanRecord(beanRecord);
    }

    /**
     * 修改主播收益记录
     *
     * @param beanRecord 主播收益记录
     * @return 结果
     */
    @Override
    public int updateBeanRecord(BeanRecord beanRecord) {
        return beanRecordMapper.updateBeanRecord(beanRecord);
    }

    /**
     * 批量删除主播收益记录
     *
     * @param ids 需要删除的主播收益记录主键
     * @return 结果
     */
    @Override
    public int deleteBeanRecordByIds(Long[] ids) {
        return beanRecordMapper.deleteBeanRecordByIds(ids);
    }

    /**
     * 删除主播收益记录信息
     *
     * @param id 主播收益记录主键
     * @return 结果
     */
    @Override
    public int deleteBeanRecordById(Long id) {
        return beanRecordMapper.deleteBeanRecordById(id);
    }
}
