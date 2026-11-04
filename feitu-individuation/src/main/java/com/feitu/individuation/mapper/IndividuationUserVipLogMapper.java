package com.feitu.individuation.mapper;

import java.util.List;
import com.feitu.individuation.domain.IndividuationUserVipLog;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * vip购买历史记录Mapper接口
 * 
 * @author feitu
 * @date 2024-01-10
 */
public interface IndividuationUserVipLogMapper extends BaseMapper<IndividuationUserVipLog>
{
    /**
     * 查询vip购买历史记录
     * 
     * @param userVipId vip购买历史记录主键
     * @return vip购买历史记录
     */
    public IndividuationUserVipLog selectIndividuationUserVipLogByUserVipId(Long userVipId);

    /**
     * 查询vip购买历史记录列表
     * 
     * @param individuationUserVipLog vip购买历史记录
     * @return vip购买历史记录集合
     */
    public List<IndividuationUserVipLog> selectIndividuationUserVipLogList(IndividuationUserVipLog individuationUserVipLog);

    /**
     * 新增vip购买历史记录
     * 
     * @param individuationUserVipLog vip购买历史记录
     * @return 结果
     */
    public int insertIndividuationUserVipLog(IndividuationUserVipLog individuationUserVipLog);

    /**
     * 修改vip购买历史记录
     * 
     * @param individuationUserVipLog vip购买历史记录
     * @return 结果
     */
    public int updateIndividuationUserVipLog(IndividuationUserVipLog individuationUserVipLog);

    /**
     * 删除vip购买历史记录
     * 
     * @param userVipId vip购买历史记录主键
     * @return 结果
     */
    public int deleteIndividuationUserVipLogByUserVipId(Long userVipId);

    /**
     * 批量删除vip购买历史记录
     * 
     * @param userVipIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteIndividuationUserVipLogByUserVipIds(Long[] userVipIds);
    /**
     * 添加日志
     */
    public int addLog(Long serVipId);
}
