package com.feitu.individuation.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.feitu.individuation.mapper.IndividuationUserVipLogMapper;
import com.feitu.individuation.domain.IndividuationUserVipLog;
import com.feitu.individuation.service.IIndividuationUserVipLogService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

/**
 * vip购买历史记录Service业务层处理
 *
 * @author feitu
 * @date 2024-01-10
 */
@Service
public class IndividuationUserVipLogServiceImpl extends ServiceImpl<IndividuationUserVipLogMapper, IndividuationUserVipLog> implements IIndividuationUserVipLogService {
    @Autowired
    private IndividuationUserVipLogMapper individuationUserVipLogMapper;

    /**
     * 查询vip购买历史记录
     *
     * @param userVipId vip购买历史记录主键
     * @return vip购买历史记录
     */
    @Override
    public IndividuationUserVipLog selectIndividuationUserVipLogByUserVipId(Long userVipId) {
        return individuationUserVipLogMapper.selectIndividuationUserVipLogByUserVipId(userVipId);
    }

    /**
     * 查询vip购买历史记录列表
     *
     * @param individuationUserVipLog vip购买历史记录
     * @return vip购买历史记录
     */
    @Override
    public List<IndividuationUserVipLog> selectIndividuationUserVipLogList(IndividuationUserVipLog individuationUserVipLog) {
        return individuationUserVipLogMapper.selectIndividuationUserVipLogList(individuationUserVipLog);
    }

    /**
     * 新增vip购买历史记录
     *
     * @param individuationUserVipLog vip购买历史记录
     * @return 结果
     */
    @Override
    public int insertIndividuationUserVipLog(IndividuationUserVipLog individuationUserVipLog) {
            return individuationUserVipLogMapper.insertIndividuationUserVipLog(individuationUserVipLog);
    }

    /**
     * 修改vip购买历史记录
     *
     * @param individuationUserVipLog vip购买历史记录
     * @return 结果
     */
    @Override
    public int updateIndividuationUserVipLog(IndividuationUserVipLog individuationUserVipLog) {
        return individuationUserVipLogMapper.updateIndividuationUserVipLog(individuationUserVipLog);
    }

    /**
     * 批量删除vip购买历史记录
     *
     * @param userVipIds 需要删除的vip购买历史记录主键
     * @return 结果
     */
    @Override
    public int deleteIndividuationUserVipLogByUserVipIds(Long[] userVipIds) {
        return individuationUserVipLogMapper.deleteIndividuationUserVipLogByUserVipIds(userVipIds);
    }

    /**
     * 删除vip购买历史记录信息
     *
     * @param userVipId vip购买历史记录主键
     * @return 结果
     */
    @Override
    public int deleteIndividuationUserVipLogByUserVipId(Long userVipId) {
        return individuationUserVipLogMapper.deleteIndividuationUserVipLogByUserVipId(userVipId);
    }
    /**
     * 添加日志
     */
    public int addLog(Long serVipId){
        return individuationUserVipLogMapper.addLog(serVipId);
    }
}
