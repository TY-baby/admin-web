package com.feitu.money.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.feitu.money.mapper.GongmallTransMapper;
import com.feitu.money.domain.GongmallTrans;
import com.feitu.money.service.IGongmallTransService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

/**
 * 工猫提现Service业务层处理
 *
 * @author feitu
 * @date 2023-12-28
 */
@Service
public class GongmallTransServiceImpl extends ServiceImpl<GongmallTransMapper, GongmallTrans> implements IGongmallTransService {
    @Autowired
    private GongmallTransMapper gongmallTransMapper;

    /**
     * 查询工猫提现
     *
     * @param id 工猫提现主键
     * @return 工猫提现
     */
    @Override
    public GongmallTrans selectGongmallTransById(Long id) {
        return gongmallTransMapper.selectGongmallTransById(id);
    }

    /**
     * 查询工猫提现列表
     *
     * @param gongmallTrans 工猫提现
     * @return 工猫提现
     */
    @Override
    public List<GongmallTrans> selectGongmallTransList(GongmallTrans gongmallTrans) {
        return gongmallTransMapper.selectGongmallTransList(gongmallTrans);
    }

    /**
     * 新增工猫提现
     *
     * @param gongmallTrans 工猫提现
     * @return 结果
     */
    @Override
    public int insertGongmallTrans(GongmallTrans gongmallTrans) {
            return gongmallTransMapper.insertGongmallTrans(gongmallTrans);
    }

    /**
     * 修改工猫提现
     *
     * @param gongmallTrans 工猫提现
     * @return 结果
     */
    @Override
    public int updateGongmallTrans(GongmallTrans gongmallTrans) {
        return gongmallTransMapper.updateGongmallTrans(gongmallTrans);
    }

    /**
     * 批量删除工猫提现
     *
     * @param ids 需要删除的工猫提现主键
     * @return 结果
     */
    @Override
    public int deleteGongmallTransByIds(Long[] ids) {
        return gongmallTransMapper.deleteGongmallTransByIds(ids);
    }

    /**
     * 删除工猫提现信息
     *
     * @param id 工猫提现主键
     * @return 结果
     */
    @Override
    public int deleteGongmallTransById(Long id) {
        return gongmallTransMapper.deleteGongmallTransById(id);
    }
}
